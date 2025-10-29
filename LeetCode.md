## 数学

### 向上取整

**使用数学公式**

```java
// 对于正整数 a 和 b，a / b 向上取整
int result = (a + b - 1) / b;
```

**使用Math.ceil()函数**

```java
// 对于正整数 a 和 b，a / b 向上取整
int result = (a + b - 1) / b;
```

**通用方法：**

```java
// 处理正负数
int result = (a + b - (b > 0 ? 1 : -1)) / b;
```

**更通用的方法：**

```java
int result = a / b + (a % b == 0 ? 0 : a * b > 0 ? 1 : 0);
```

## 链表

### 链表定义

```java
public class ListNode {
    int val;
    ListNode next;
    ListNode(){

    }
    ListNode(int val){
        this.val = val;
    }

    ListNode(int val, ListNode next){
        this.val = val;
        this.next = next;
    }
}
```



### 环形链表2

**题解：**https://leetcode.cn/problems/linked-list-cycle-ii/solutions/1999271/mei-xiang-ming-bai-yi-ge-shi-pin-jiang-t-nvsq/

**关键：**从相遇点开始，再走a步就恰好走到入环口了。虽然不知道a是多少，但可以让头节点和慢指针同时走，恰好走a步后二者相遇，且相遇点就在入环口。

洋哥您好，我mentor让我梳理一些老服务，然后我去找对接的负责人问服务有没有在正常使用，他们有些人回复说让我去看一下这些服务还有没有流量，所以我想请教一下您有没有什么看板可以通过搜索服务名来确定这个服务还在没在正常使用。

### 链表中间节点

**快慢双指针 fast, slow：**「快指针 fast」每轮走 2 步，「慢指针 slow」每轮走 1 步。fast 的步数恒为 slow 的 2 倍，因此当快指针遍历完链表时，慢指针就指向链表中间节点。而由于长度为偶数的链表有两个中间节点，因此需要分两种情况考虑：

+ 链表长度为奇数： 当 fast 走到链表「尾节点」时，slow 正好走到「中间节点」。
+ 链表长度为偶数： 当 fast 走到「null」时（越过「尾节点」后），slow 正好走到「第二个中间节点」。
  总结以上规律，应在当 fast 遇到或越过尾节点 时跳出循环，并返回 slow 即可。

```java
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}
```



### 归并排序链表

**题解：**https://leetcode.cn/problems/sort-list/solutions/13728/sort-list-gui-bing-pai-xu-lian-biao-by-jyd/?envType=study-plan-v2&envId=top-100-liked

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null){
            return head;
        }

        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode tmp = slow.next;
        slow.next = null;

        ListNode left =sortList(head);
        ListNode right = sortList(tmp);

        ListNode h = new ListNode(0);
        ListNode res = h;

        while (left != null && right != null){
            if (left.val < right.val){
                h.next = left;
                left = left.next;
            }else {
                h.next = right;
                right = right.next;
            }
            h = h.next;
        }
        h.next = left != null ? left : right;
        return res.next;
    }
}
```

## 二叉树

### 二叉树定义

```java
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(){}
    TreeNode(int val){
        this.val = val;
    }
    TreeNode(int val, TreeNode left, TreeNode right){
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
```

### 平衡二叉树



### 层序遍历

```java
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null){
            return List.of();
        }

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        List<List<Integer>> ans = new ArrayList<>();
        while (!queue.isEmpty()){
            int n = queue.size();
            List<Integer> temp = new ArrayList<>(n);
            while (n-- > 0){
                TreeNode node = queue.poll();
                temp.add(node.val);
                if (node.left != null){
                    queue.add(node.left);
                }
                if (node.right != null){
                    queue.add(node.right);
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}
```

### 前序与中序遍历构造二叉树

题解：https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/solutions/255811/cong-qian-xu-yu-zhong-xu-bian-li-xu-lie-gou-zao-9/?envType=study-plan-v2&envId=top-100-liked

```java
class Solution {
    private Map<Integer, Integer> indexMap;

    public TreeNode myBuildTree(int[] preorder, int[] inorder, int preorder_left, int preorder_right, int inorder_left, int inorder_right) {
        if (preorder_left > preorder_right) {
            return null;
        }

        // 前序遍历中的第一个节点就是根节点
        int preorder_root = preorder_left;
        // 在中序遍历中定位根节点
        int inorder_root = indexMap.get(preorder[preorder_root]);
        
        // 先把根节点建立出来
        TreeNode root = new TreeNode(preorder[preorder_root]);
        // 得到左子树中的节点数目
        int size_left_subtree = inorder_root - inorder_left;
        // 递归地构造左子树，并连接到根节点
        // 先序遍历中「从 左边界+1 开始的 size_left_subtree」个元素就对应了中序遍历中「从 左边界 开始到 根节点定位-1」的元素
        root.left = myBuildTree(preorder, inorder, preorder_left + 1, preorder_left + size_left_subtree, inorder_left, inorder_root - 1);
        // 递归地构造右子树，并连接到根节点
        // 先序遍历中「从 左边界+1+左子树节点数目 开始到 右边界」的元素就对应了中序遍历中「从 根节点定位+1 到 右边界」的元素
        root.right = myBuildTree(preorder, inorder, preorder_left + size_left_subtree + 1, preorder_right, inorder_root + 1, inorder_right);
        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        // 构造哈希映射，帮助我们快速定位根节点
        indexMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < n; i++) {
            indexMap.put(inorder[i], i);
        }
        return myBuildTree(preorder, inorder, 0, n - 1, 0, n - 1);
    }
}
```



### 中序遍历

```java
package binaryTree;

import java.util.ArrayList;
import java.util.List;

public class MidOrderTraversal {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        inorder(root, res);
        return res;
    }

    private void inorder(TreeNode root, List<Integer> res) {
        if (root == null){
            return;
        }
        inorder(root.left, res);
        res.add(root.val);
        inorder(root.right, res);
    }
}
```

**二叉树**

```
        1
       / \
      2   3
     / \
    4   5
```

#### 递归调用栈变化

📥 表示入栈，📤 表示出栈。

1️⃣ 开始调用 `inorder(1)`

> 📥 inorder(1)
> [ 栈 ]
> inorder(1)
>
> res: []

2️⃣ 进入左子树 → `inorder(2)`

> 📥 inorder(2)
> [ 栈 ]
> inorder(2)
> inorder(1)
>
> res: []

3️⃣ 进入左子树 → `inorder(4)`

> 📥 inorder(4)
> [ 栈 ]
> inorder(4)
> inorder(2)
> inorder(1)
>
> res: []

4️⃣ 左子树为空 → 返回

> 📤 inorder(null) 返回
> [ 栈 ]
> inorder(4)
> inorder(2)
> inorder(1)
>
> res: []

5️⃣ 访问 4

> 访问 4 → res = [4]

6️⃣ 右子树为空 → 返回

> 📤 inorder(null) 返回
> 📤 inorder(4) 返回
> [ 栈 ]
> inorder(2)
> inorder(1)
>
> res: [4]

7️⃣ 访问 2

> 访问 2 → res = [4, 2]

8️⃣ 进入右子树 → `inorder(5)`

> 📥 inorder(5)
> [ 栈 ]
> inorder(5)
> inorder(2)
> inorder(1)
>
> res: [4, 2]

9️⃣ 左子树为空 → 返回

> 📤 inorder(null) 返回

🔟 访问 5

> 访问 5 → res = [4, 2, 5]

1️⃣1️⃣ 右子树为空 → 返回

> 📤 inorder(null) 返回
> 📤 inorder(5) 返回
> 📤 inorder(2) 返回
> [ 栈 ]
> inorder(1)
>
> res: [4, 2, 5]

1️⃣2️⃣ 访问 1

> 访问 1 → res = [4, 2, 5, 1]

1️⃣3️⃣ 进入右子树 → `inorder(3)`

> 📥 inorder(3)
> [ 栈 ]
> inorder(3)
> inorder(1)
>
> res: [4, 2, 5, 1]

1️⃣4️⃣ 左子树为空 → 返回

> 📤 inorder(null) 返回

1️⃣5️⃣ 访问 3

> 访问 3 → res = [4, 2, 5, 1, 3]

1️⃣6️⃣ 右子树为空 → 返回

> 📤 inorder(null) 返回
> 📤 inorder(3) 返回
> 📤 inorder(1) 返回
>
> [ 栈空 ]
> res: [4, 2, 5, 1, 3]



## 二叉树DFS遍历

```java
void traverse(TreeNode root) {
    // 判断 base case
    if (root == null) {
        return;
    }
    // 访问两个相邻结点：左子结点、右子结点
    traverse(root.left);
    traverse(root.right);
}
```

可以看到，二叉树的 DFS 有两个要素：「访问相邻结点」和「判断 base case」。

+ 第一个要素是访问相邻结点。二叉树的相邻结点非常简单，只有左子结点和右子结点两个。二叉树本身就是一个递归定义的结构：一棵二叉树，它的左子树和右子树也是一棵二叉树。那么我们的 DFS 遍历只需要递归调用左子树和右子树即可。
+ 第二个要素是 判断 base case。一般来说，二叉树遍历的 base case 是 root == null。这样一个条件判断其实有两个含义：一方面，这表示 root 指向的子树为空，不需要再往下遍历了。另一方面，在 root == null 的时候及时返回，可以让后面的 root.left 和 root.right 操作不会出现空指针异常。

## 网格DFS遍历

### 岛屿数量

```java
class Solution {
    private static final int[][] DIRS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}}; // 左右上下
    public int numIslands(char[][] grid){
        if (grid == null || grid.length == 0){
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;
        int cnt = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1'){
                    cnt++;
                    dfs(grid, i, j);
                }
            }
        }
        return cnt;
    }
    private void dfs(char[][] grid, int i, int j) {
        if (i<0 || i>=grid.length || j<0 || j>=grid[0].length || grid[i][j]=='0' || grid[i][j]=='2'){
            return;
        }
        grid[i][j] = '2';
        for (int[] dir : DIRS) {
            int xx = i + dir[0];
            int yy = j + dir[1];
            if (0<=xx && xx<grid.length && 0<=yy && yy<grid[0].length && grid[xx][yy]=='1'){
                dfs(grid, xx, yy);
            }
        }
    }
}
```

### 水域大小

```java
class Solution {
    private static final int DIRS[][] = {{0,-1},{0,1},{1,0},{-1,0},{-1,1},{1,1},{1,-1},{-1,-1}};
    public int[] pondSizes(int[][] land) {
        int m =land.length;
        int n = land[0].length;
        List<Integer> sizeLists = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0){
                    sizeLists.add(dfs(land, i, j));
                }
            }
        }
        int[] res = new int[sizeLists.size()];
        for (int i = 0; i < sizeLists.size(); i++) {
            res[i] = sizeLists.get(i);
        }
        Arrays.sort(res);
        return res;
    }
    private int dfs(int[][] land, int i, int j) {
        if (i<0 || i>=land.length || j<0 || j>=land[0].length || land[i][j]!=0){
            return 0;
        }
        int size = 1;
        land[i][j] = -1;
        for (int[] dir : DIRS) {
            int x = i + dir[0];
            int y = j + dir[1];
            size += dfs(land, x, y);
        }
        return size;
    }
}
```



```java
void dfs(int[][] grid, int r, int c) {
    // 判断 base case
    if (!inArea(grid, r, c)) {
        return;
    }
    // 如果这个格子不是岛屿，直接返回
    if (grid[r][c] != 1) {
        return;
    }
    grid[r][c] = 2; // 将格子标记为「已遍历过」
    
    // 访问上、下、左、右四个相邻结点
    dfs(grid, r - 1, c);
    dfs(grid, r + 1, c);
    dfs(grid, r, c - 1);
    dfs(grid, r, c + 1);
}

// 判断坐标 (r, c) 是否在网格中
boolean inArea(int[][] grid, int r, int c) {
    return 0 <= r && r < grid.length 
        	&& 0 <= c && c < grid[0].length;
}
```

## 网格BFS遍历

### 地图分析

题解：https://leetcode.cn/problems/as-far-from-land-as-possible/solutions/147423/di-tu-fen-xi-by-leetcode-solution/

**方法一：广度优先搜索（超时）**

```java
class Solution {
    static int[] dx = {-1, 0, 1, 0};
    static int[] dy = {0, 1, 0, -1};
    int n;
    int[][] grid;

    public int maxDistance(int[][] grid) {
        this.n = grid.length;
        this.grid = grid;
        int ans = -1;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    ans = Math.max(ans, findNearestLand(i, j));
                }
            }
        }
        return ans;
    }

    public int findNearestLand(int x, int y) {
        boolean[][] vis = new boolean[n][n];
        Queue<int[]> queue = new LinkedList<int[]>();
        queue.offer(new int[]{x, y, 0});
        vis[x][y] = true;
        while (!queue.isEmpty()) {
            int[] f = queue.poll();
            for (int i = 0; i < 4; ++i) {
                int nx = f[0] + dx[i], ny = f[1] + dy[i];
                if (!(nx >= 0 && nx < n && ny >= 0 && ny < n)) {
                    continue;
                }
                if (!vis[nx][ny]) {
                    queue.offer(new int[]{nx, ny, f[2] + 1});
                    vis[nx][ny] = true;
                    if (grid[nx][ny] == 1) {
                        return f[2] + 1;
                    }
                }
            }
        }
        return -1;
    }
}
```

**方法二：多源最短路**

```java
class Solution {
    public int maxDistance(int[][] grid){
        int[][] dirs = {{0,-1},{0,1},{1,0},{-1,0}};
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1){
                    // 将所有陆地都放入队列中
                    queue.add(new int[]{i, j});
                }
            }
        }

        if (queue.size() == 0 || queue.size() == m*n){
            return -1;
        }
        int dis = -1;
        while (!queue.isEmpty()){
            dis++;
            int size = queue.size();
            while (size-->0){
                int[] temp = queue.poll();
                int x = temp[0];
                int y = temp[1];
                for (int[] dir : dirs) {
                    int xx = x + dir[0];
                    int yy = y + dir[1];
                    if (xx<0 || xx>=m || yy<0 || yy>=n || grid[xx][yy]!=0){
                        continue;
                    }
                    grid[xx][yy] = 2;
                    queue.add(new int[]{xx, yy});
                }
            }
        }
        return dis;
    }
}
```



## 三色标记法

<img src="assets/1731932427-qCTQYV-lc207.png" alt="lc207.png" style="zoom:33%;" />

例如 1→2→3→4→2，走到 4 的时候，发现下一个节点 2 在递归栈中（正在访问中），那么就找到了环。

注：我们说节点 x「正在访问中」，是说我们正在递归处理节点 x 以及它的后续节点，dfs(x) 尚未结束。

具体思路
对于每个节点 x，都定义三种颜色值（状态值）：

0：节点 x 尚未被访问到。
1：节点 x 正在访问中，dfs(x) 尚未结束。
2：节点 x 已经完全访问完毕，dfs(x) 已返回。

⚠误区：不能只用两种状态表示节点「没有访问过」和「访问过」。例如上图，我们先 dfs(0)，再 dfs(1)，此时 1 的邻居 0 已经访问过，但这并不能表示此时就找到了环。

算法流程：

1. 建图：把每个 prerequisites[i]=[a,b] 看成一条有向边 b→a，构建一个有向图 g。
2. 创建长为 numCourses 的颜色数组 colors，所有元素值初始化成 0。
3. 遍历 colors，如果 colors[i]=0，则调用递归函数 dfs(i)。
4. 执行 dfs(x)：
   1. 首先标记 colors[x]=1，表示节点 x 正在访问中。
   2. 然后遍历 x 的邻居 y。如果 colors[y]=1，则找到环，返回 true。如果 colors[y]=0（没有访问过）且 dfs(y) 返回了 true，那么 dfs(x) 也返回 true。
   3. 如果没有找到环，那么先标记 colors[x]=2，表示 x 已经完全访问完毕，然后返回 false。
5. 如果 *dfs*(*i*) 返回 true，那么找到了环，返回 false。
6. 如果遍历完所有节点也没有找到环，返回 true。

## 前缀和

题解：https://leetcode.cn/problems/subarray-sum-equals-k/solutions/2781031/qian-zhui-he-ha-xi-biao-cong-liang-ci-bi-4mwr/

```java
class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int[] sum = new int[n+1];
        Arrays.fill(sum, 0);
        for (int i = 0; i < nums.length; i++) {
            sum[i+1] = sum[i] + nums[i];
        }

        int ans = 0;
        Map<Integer, Integer> cnt = new HashMap<>(n+1, 1);
        for (int num : sum) {
            ans += cnt.getOrDefault(num-k, 0);
            cnt.merge(num, 1, Integer::sum);
        }

        return ans;
    }
}
```



```java
public class NumArray {

    private final int[] s;
    public NumArray(int[] nums){
        s = new int[nums.length+1];
        for (int i = 0; i < nums.length; i++) {
            s[i+1] = s[i] + nums[i];
        }
    }

    public int sumRange(int left, int right){
        return s[right+1] - s[left];
    }
}
```

## 二分算法

```java
int mid = left + (right - left) / 2;
```

题解1：https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/solutions/1980196/er-fen-cha-zhao-zong-shi-xie-bu-dui-yi-g-t9l9/

题解2：https://leetcode.cn/problems/h-index-ii/solutions/2504326/tu-jie-yi-tu-zhang-wo-er-fen-da-an-si-ch-d15k/

闭区间写法：

+ target在端点以外
  +  left：[0, nums.length]
  + right：[-1, nums.length-1]
+ target在区间内
  + left最终在target所在位置

```java
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int start = lowerBound(nums, target);
        if (start == nums.length || nums[start] != target) {
            return new int[]{-1, -1};
        }
        int end = lowerBound(nums, target+1) - 1;
        return new int[]{start, end};
    }
    private int lowerBound(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                right = mid - 1;
            }else {
                left = mid + 1;
            }
        }
        // 循环结束后 left = right+1
        // 此时 nums[left-1] < target 而 nums[left] = nums[right+1] >= target
        // 所以 left 就是第一个 >= target 的元素下标
        return left;
    }
}
```

### 二分查找求最大

题解：https://leetcode.cn/problems/h-index-ii/solutions/2504326/tu-jie-yi-tu-zhang-wo-er-fen-da-an-si-ch-d15k/



## 排序

### 归并排序

```java
package sort;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 3, 6, 1, 7, 9, 4};
        mergeSort(arr, 0, arr.length-1);
    }

    private static void mergeSort(int[] arr, int left, int right) {
        if (left >= right){
            return;
        }
        int mid = (left + right)/2;
        mergeSort(arr, 0, mid);
        mergeSort(arr, mid+1, right);
        mergeArr(arr, left, mid, right);
    }

    private static void mergeArr(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right-left+1];
        int i = left, j = mid + 1, k = 0; // left=0, mid=0, right=1, i=0, j=1
        while (i <= mid && j <= right){
            if (arr[i] <= arr[j]){
                temp[k++] = arr[i++];
            }else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid){
            temp[k++] = arr[i++];
        }

        while (j <= right){
            temp[k++] = arr[j++];
        }

        for (int p = 0; p < temp.length; p++) {
            arr[left+p] = temp[p];
        }
    }
}
```

**调用树状图：**数组初始为 `{5, 2, 8, 3, 6, 1, 7, 9, 4}`，长度为 9，索引从 0 到 8。

```text
mergeSort(0,8)
  mergeSort(0,4)
    mergeSort(0,2)
      mergeSort(0,1)
        mergeSort(0,0) -> return
        mergeSort(1,1) -> return
        mergeArr(0,0,1) -> [2,5]
      mergeSort(2,2) -> return
      mergeArr(0,1,2) -> [2,5,8]
    mergeSort(3,4)
      mergeSort(3,3) -> return
      mergeSort(4,4) -> return
      mergeArr(3,3,4) -> [3,6]
    mergeArr(0,2,4) -> [2,3,5,6,8]
  mergeSort(5,8)
    mergeSort(5,6)
      mergeSort(5,5) -> return
      mergeSort(6,6) -> return
      mergeArr(5,5,6) -> [1,7]
    mergeSort(7,8)
      mergeSort(7,7) -> return
      mergeSort(8,8) -> return
      mergeArr(7,7,8) -> [4,9]
    mergeArr(5,6,8) -> [1,4,7,9]
  mergeArr(0,4,8) -> [1,2,3,4,5,6,7,8,9]
```



## 回溯

**算法模板**

![re-model.png](assets/1753063948-gKWlUL-re-model.png)

回溯算法入门级详解 + 练习：https://leetcode.cn/problems/permutations/solutions/9914/hui-su-suan-fa-python-dai-ma-java-dai-ma-by-liweiw/

回溯算法题型合集：https://leetcode.cn/problems/subsets/solutions/6899/hui-su-suan-fa-by-powcai-5/?envType=study-plan-v2&envId=top-100-liked

```java
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;


public class Solution {

    public List<List<Integer>> permute(int[] nums) {
        int len = nums.length;
        // 使用一个动态数组保存所有可能的全排列
        List<List<Integer>> res = new ArrayList<>();
        if (len == 0) {
            return res;
        }

        boolean[] used = new boolean[len];
        Deque<Integer> path = new ArrayDeque<>(len);

        dfs(nums, len, 0, path, used, res);
        return res;
    }

    private void dfs(int[] nums, int len, int depth,
                     Deque<Integer> path, boolean[] used,
                     List<List<Integer>> res) {
        if (depth == len) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < len; i++) {
            if (!used[i]) {
                path.addLast(nums[i]);
                used[i] = true;

                System.out.println("  递归之前 => " + path);
                dfs(nums, len, depth + 1, path, used, res);

                used[i] = false;
                path.removeLast();
                System.out.println("递归之后 => " + path);
            }
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        Solution solution = new Solution();
        List<List<Integer>> lists = solution.permute(nums);
        System.out.println(lists);
    }
}
```



### 组合总和1

> **示例 1：**
>
> ```
> 输入：candidates = [2,3,6,7], target = 7
> 输出：[[2,2,3],[7]]
> 解释：
> 2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
> 7 也是一个候选， 7 = 7 。
> 仅有这两种组合。
> ```
>
> **示例 2：**
>
> ```
> 输入: candidates = [2,3,5], target = 8
> 输出: [[2,2,2,2],[2,3,3],[3,5]]
> ```

**方法一：**

```java
public List<List<Integer>> combinationSum(int[] candidates, int target){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> combine = new ArrayList<>();
        dfs(candidates, target, ans, combine, 0);
        return ans;
    }

    private void dfs(int[] candidates, int target, List<List<Integer>> ans, List<Integer> combine, int idx) {
        // candidates数组被全部用完
        if (idx == candidates.length){
            return;
        }

        if (target == 0){
            ans.add(new ArrayList<>(combine));
            return;
        }

        // 直接跳过
        dfs(candidates, target, ans, combine, idx+1);
        // 选择当前数
        if (target - candidates[idx] >= 0){
            combine.add(candidates[idx]);
            dfs(candidates, target - candidates[idx], ans, combine, idx);
            combine.remove(combine.size()-1);
        }
    }
```

**方法二：**https://leetcode.cn/problems/combination-sum/solutions/2363929/39-zu-he-zong-he-hui-su-qing-xi-tu-jie-b-9zx7/

```java
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> path = new ArrayList<>();
        Arrays.sort(candidates);
        int start = 0;
        List<List<Integer>> res = new ArrayList<>();
        backTrack(path, candidates, target, res, start);
        return res;
    }

    private void backTrack(List<Integer> path, int[] candidates, int target, List<List<Integer>> res, int start) {
        // 子集和等于 target 时，记录解
        if (target == 0){
            res.add(new ArrayList<>(path));
            return;
        }

        // 剪枝2：从start开始遍历，避免产生重复子集
        for (int i = start; i < candidates.length; i++) {
            // 剪枝一：若子集和超过 target ，则直接结束循环
            // 这是因为数组已排序，后边元素更大，子集和一定超过 target
            if (target - candidates[i] < 0){
                break;
            }
            path.add(candidates[i]);
            // 进行下一轮选择
            backTrack(path, candidates, target-candidates[i], res, i);
            // 回退：撤销选择，恢复到之前的状态
            path.remove(path.size() - 1);
        }
    }
}
```

### 组合总和2

> **示例 1:**
>
> ```
> 输入: candidates = [10,1,2,7,6,1,5], target = 8,
> 输出:
> [
> [1,1,6],
> [1,2,5],
> [1,7],
> [2,6]
> ]
> ```
>
> **示例 2:**
>
> ```
> 输入: candidates = [2,5,2,1,2], target = 5,
> 输出:
> [
> [1,2,2],
> [5]
> ]
> ```

```java
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        Arrays.sort(candidates);
        int start = 0;
        dfs(candidates, path, target, res, start);
        return res;
    }

    private void dfs(int[] candidates, List<Integer> path, int target, List<List<Integer>> res, int idx) {
        // 子集和等于 target 时，记录解
        if (target == 0){
            res.add(new ArrayList<>(path));
            return;
        }

        // 遍历所有选择
        // 剪枝二：从 start 开始遍历，避免生成重复子集
        // 剪枝三：从 start 开始遍历，避免重复选择同一元素
        for (int i = idx; i < candidates.length; i++) {
            // 剪枝一：若子集和超过 target，则直接结束循环
            // 这是因为数组已排序，后边元素更大，子集和一定超过 target
            if (target - candidates[i] < 0) {
                break;
            }

            // 剪枝四：如果该元素与左边元素相等，说明该搜索分支重复，直接跳过
            if (i > idx && candidates[i] == candidates[i-1]){
                continue;
            }

            // 尝试：做出选择，更新 target, start
            path.add(candidates[i]);

            // 进行下一轮选择
            dfs(candidates, path, target-candidates[i], res, i+1);

            path.remove(path.size()-1);
        }

    }
}
```

<img src="https://pic.leetcode.cn/1690625346-mkEVHR-subset_sum_ii.png" alt="subset_sum_ii.png" style="zoom: 33%;" />

### 全排列1

```java
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int len = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        if (len == 0){
            return ans;
        }

        boolean[] used = new boolean[len];
        Deque<Integer> path = new ArrayDeque<>(len);
        dfs(nums, len, 0, path, used, ans);
        return ans;
    }

    private void dfs(int[] nums, int len, int depth,
                     Deque<Integer> path, boolean[] used,
                     List<List<Integer>> ans) {
        if (depth == len){
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < len; i++) {
            if (!used[i]){
                used[i] = true;
                path.addLast(nums[i]);

                dfs(nums, len, depth+1, path, used, ans);

                used[i] = false;
                path.removeLast();
            }
        }
    }
}
```

### 全排列2

```java
class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        Arrays.sort(nums);
        int start = 0;
        dfs(nums, ans, path, start, used);
        return ans;
    }

    private void dfs(int[] nums, List<List<Integer>> ans, List<Integer> path, int start, boolean[] used) {
        if (start == nums.length){
            ans.add(new ArrayList<Integer>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i] || (i>0 && nums[i]==nums[i-1] && !used[i-1])){
                continue;
            }

            path.add(nums[i]);
            used[i] = true;

            dfs(nums, ans, path, start+1, used);

            used[i] = false;
            path.remove(start);
        }
    }
}
```

### 子集

**示例 1：**

```
输入：nums = [1,2,3]
输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
```

**方法一：**

```java
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0, nums, res, new ArrayList<>());
        return res;
    }

    private void backtrack(int index, int[] nums, List<List<Integer>> res, ArrayList<Integer> temp) {
        res.add(new ArrayList<>(temp));
        for (int j = index; j < nums.length; j++){
            temp.add(nums[j]);
            backtrack(j+1, nums, res, temp);
            temp.remove(temp.size() - 1);
        }
    }
}
```

**方法二：**https://leetcode.cn/problems/subsets/solutions/420294/zi-ji-by-leetcode-solution/

```java
class Solution {
    List<Integer> t = new ArrayList<Integer>();
    List<List<Integer>> ans = new ArrayList<List<Integer>>();

    public List<List<Integer>> subsets(int[] nums) {
        dfs(0, nums);
        return ans;
    }

    public void dfs(int cur, int[] nums) {
        if (cur == nums.length) {
            ans.add(new ArrayList<Integer>(t));
            return;
        }
        t.add(nums[cur]);
        dfs(cur + 1, nums);
        t.remove(t.size() - 1);
        dfs(cur + 1, nums);
    }
}
```

方法3：https://leetcode.cn/problems/subsets/solutions/2059409/hui-su-bu-hui-xie-tao-lu-zai-ci-pythonja-8tkl/

```java
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        dfs(0, nums, path, ans);
        return ans;
    }

    private void dfs(int i, int[] nums, List<Integer> path, List<List<Integer>> ans) {
        if (i == nums.length) { // 子集构造完毕
            ans.add(new ArrayList<>(path)); // 复制 path
            return;
        }

        // 不选 nums[i]
        dfs(i + 1, nums, path, ans);

        // 选 nums[i]
        path.add(nums[i]);
        dfs(i + 1, nums, path, ans);
        path.removeLast(); // path.remove(path.size() - 1);
    }
}
```

## 大根堆、小根堆

默认是小根堆（前减后），构建大根堆，需要自定义比较器（后减前）。

```java
public class MaxHeap {
    private static class Pair{
        int value;
        int index;

        public Pair(int value, int index){
            this.value = value;
            this.index = index;
        }
    }
    public static void main(String[] args) {

        // 默认是小根堆
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(5);
        minHeap.offer(2);
        minHeap.offer(8);
        System.out.println(minHeap.peek());

        // 构建大根堆，需要自定义比较器
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b -a);
        maxHeap.offer(5);
        maxHeap.offer(2);
        maxHeap.offer(9);
        System.out.println(maxHeap.peek());

        PriorityQueue<Pair> pq =new PriorityQueue<>((a, b) -> b.value - a.value);
        pq.offer(new Pair(10, 1));
        pq.offer(new Pair(5, 2));
        System.out.println(pq.peek().value);
    }
}
```



## 贪心

## 动态规划

回顾：零钱兑换、单词拆分、不同路径、最小路径和

背包问题、打家劫舍、股票问题、子序列问题



完全背包问题：https://leetcode.cn/problems/perfect-squares/solutions/1413224/by-flix-sve5/?envType=study-plan-v2&envId=top-100-liked



### 爬楼梯（入门）

题解：https://leetcode.cn/problems/climbing-stairs/solutions/2560716/jiao-ni-yi-bu-bu-si-kao-dong-tai-gui-hua-7zm1/

### 使用最小花费爬楼梯（入门）

题解：https://leetcode.cn/problems/min-cost-climbing-stairs/solutions/2569116/jiao-ni-yi-bu-bu-si-kao-dong-tai-gui-hua-j99e/

### 打家劫舍

方法一：https://leetcode.cn/problems/house-robber/solutions/263856/da-jia-jie-she-by-leetcode-solution/?envType=study-plan-v2&envId=top-100-liked

```java
class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (nums == null || n == 0){
            return 0;
        }

        if (n == 1){
            return nums[0];
        }

        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i-1], dp[i-2]+nums[i]);
        }

        return dp[n-1];
    }
}
```



### 不同路径

官方题解：https://leetcode.cn/problems/unique-paths/solutions/514311/bu-tong-lu-jing-by-leetcode-solution-hzjf/?envType=study-plan-v2&envId=top-100-liked

灵茶题解：https://leetcode.cn/problems/unique-paths/solutions/3062432/liang-chong-fang-fa-dong-tai-gui-hua-zu-o5k32/（特别注意递推）

**动态规划**

```java
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        for (int i = 0; i < n; i++) {
            dp[0][i] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i][j-1] + dp[i-1][j];
            }
        }

        return dp[m-1][n-1];
    }
}
```

**优化：**使用滚动数组将二维数组压缩成一维数组

```
class Solution {
    public int uniquePaths(int m, int n) {
        int[] f = new int[n];
        for (int i = 0; i < n; i++) {
            f[i] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                f[j] += f[j-1];
            }
        }

        return f[n-1];
    }
}
```



### 完全平方数

递推：https://leetcode.cn/problems/perfect-squares/description/?envType=study-plan-v2&envId=top-100-liked

```java
class Solution {
    private static final int N = 10000;
    private static final int[][] f = new int[101][N + 1];

    static {
        Arrays.fill(f[0], Integer.MAX_VALUE);
        f[0][0] = 0;
        for (int i = 1; i * i <= N; i++) {
            for (int j = 0; j <= N; j++) {
                if (j < i * i) {
                    f[i][j] = f[i - 1][j]; // 只能不选
                } else {
                    f[i][j] = Math.min(f[i - 1][j], f[i][j - i * i] + 1); // 不选 vs 选
                }
            }
        }
    }

    public int numSquares(int n) {
        return f[(int) Math.sqrt(n)][n]; // 也可以写 f[100][n]
    }
}
```

### 编辑距离

题解：https://leetcode.cn/problems/edit-distance/solutions/189676/edit-distance-by-ikaruga/?envType=study-plan-v2&envId=top-100-liked



## 网格图dp

### 最小路径和

题解1：https://leetcode.cn/problems/minimum-path-sum/solutions/3045828/jiao-ni-yi-bu-bu-si-kao-dpcong-ji-yi-hua-zfb2/

题解2：https://leetcode.cn/problems/minimum-path-sum/solutions/342122/zui-xiao-lu-jing-he-by-leetcode-solution/



## 0-1背包dp

### 分割等和子集

题解：https://leetcode.cn/problems/partition-equal-subset-sum/solutions/2785266/0-1-bei-bao-cong-ji-yi-hua-sou-suo-dao-d-ev76/



## 并查集

### 冗余连接

https://leetcode.cn/problems/redundant-connection/description/

```java
class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n+1];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int i = 0; i < n; i++) {
            int[] edge = edges[i];
            int node1 = edge[0], node2 = edge[1];
            if (find(parent, node1) != find(parent, node2)){
                union(parent, node1, node2);
            }else {
                return edge;
            }
        }
        return new int[0];
    }
    private void union(int[] parent, int index1, int index2) {
        parent[find(parent, index1)] = find(parent, index2);
    }

    private int find(int[] parent, int index) {
        if (parent[index] != index){
            parent[index] = find(parent, parent[index]);
        }
        return parent[index];
    }
}
```



```java
	private void union(int[] parent, int index1, int index2) {
        parent[find(parent, index1)] = find(parent, index2);
    }
    
    private int find(int[] parent, int index) {
        while (parent[index] != index){
            parent[index] = parent[parent[index]];
            index = parent[index];
        }
        return index;
    }
```





## 滚动数组压缩

原始二维数组解法：`f[i][j]` 表示从起点 `(0, 0)` 到达 `(i, j)` 的不同路径数量。其递推关系是：<img src="assets/{BB8D535B-00E8-44AA-9552-ECF6D0F12C77}.png" alt="{BB8D535B-00E8-44AA-9552-ECF6D0F12C77}" style="zoom: 80%;" />

这意味着到达 `(i, j)` 的路径数等于从上方 `(i-1, j)` 到达的路径数加上从左方 `(i, j-1)` 到达的路径数。在计算 `f[i][j]` 时，我们只需要 **上一行** (`i-1`) 和 **当前行** (`i`) 的数据。具体来说，`f[i][j]` 的计算依赖于 `f[i-1][j]` (上一行的同一列) 和 `f[i][j-1]` (当前行的前一列)。

**优化步骤：**

**初始化一维数组：**

- 我们创建一个大小为 `n` (列数) 的一维数组 `f`。
- 在原始二维解法中，第一行 `f[0][j]` 都是 `1`，因为从 `(0,0)` 到 `(0,j)` 只有一条路径（一直向右）。所以，我们将一维数组 `f` 的所有元素初始化为 `1`。这代表了我们二维数组的第一行。

**迭代计算：**

- 我们开始迭代，从第二行（`i = 1`）开始，一直到最后一行（`m-1`）。
- 对于每一行 `i`，我们再次从第二列（`j = 1`）开始迭代，直到最后一列（`n-1`）。
- 在内层循环中，我们更新 `f[j]`。这里的 `f[j]` 在**更新前**代表了上一行（`i-1`）中第 `j` 列的值（即 `f[i-1][j]`）。而 `f[j-1]` 代表了**当前行**（`i`）中第 `j-1` 列的值（即 `f[i][j-1]`，因为 `f[j-1]` 已经在当前行的计算中被更新过了）。
- 因此，更新公式 `f[j] += f[j-1]` 实际上是在执行：`f[i][j] = f[i-1][j] + f[i][j-1]`。
  - `f[j]` (更新前的) 是 `f[i-1][j]`
  - `f[j-1]` (更新后的) 是 `f[i][j-1]`
  - 所以 `f[j] = f[j] + f[j-1]` 相当于 `f[i][j] = f[i-1][j] + f[i][j-1]`。

**结果：**

- 当所有行都计算完毕后，一维数组 `f` 的最后一个元素 `f[n-1]` 就存储了到达 `(m-1, n-1)` 的不同路径数量。

**举例：**

```
f = [[1, 1, 1],
     [1, 2, 3],
     [1, 3, 6]]
```

## Map常用函数

```java
import java.util.HashMap;
 
public class Test {
    @org.junit.Test
    public void hashmapTest() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("key1", "hhh233");
        hashMap.put("key2", "456");
        hashMap.put("key3", "hello");
 
        for (String key : hashMap.keySet()) {
            System.out.println("键名:" + key);
        }
 
        for (String value : hashMap.values()) {
            System.out.println("键值:" + value);
        }
 
    }
}

Map<Integer, Integer> idx = new HashMap<>(n, 1);
if (idx.containsKey(nums2[i])){
                stack.push(nums2[i]);
   }
```

### 增删改查

- `put(K key, V value)`: 将键值对添加到 `HashMap` 中。
- `putAll(Map<? extends K, ? extends V> m)`: 将指定 `Map` 中的所有键值对添加到当前 `HashMap` 中。
- `putIfAbsent(K key, V value)`: 如果 `HashMap` 中不存在指定的键，则将指定的键值对插入。
- `remove(Object key)`: 删除 `HashMap` 中指定键 `key` 的映射关系。
- `remove(Object key, Object value)`: 仅当 `key` 当前映射到 `value` 时，才删除该条目。
- `replace(K key, V value)`: 替换 `HashMap` 中指定 `key` 对应的 `value`。
- `replace(K key, V oldValue, V newValue)`: 仅当 `key` 当前映射到 `oldValue` 时，才将其替换为 `newValue`。
- `replaceAll(BiFunction<? super K, ? super V, ? extends V> function)`: 使用给定的函数作用于每个映射条目，从而替换其值。
- `get(Object key)`: 获取指定 `key` 对应的 `value`。
- `getOrDefault(Object key, V defaultValue)`: 获取指定 `key` 对应的 `value`；如果找不到 `key`，则返回设置的默认值。

### 集合视图与计算

- `containsKey(Object key)`: 检查 `HashMap` 中是否存在指定的 `key` 对应的映射关系。
- `containsValue(Object value)`: 检查 `HashMap` 中是否存在指定的 `value` 对应的映射关系。
- `isEmpty()`: 判断 `HashMap` 是否为空。
- `size()`: 计算 `HashMap` 中键/值对的数量。
- `clear()`: 删除 `HashMap` 中的所有键/值对。
- `clone()`: 复制一份 `HashMap`。
- `entrySet()`: 返回 `HashMap` 中所有映射项的集合视图。
- `keySet()`: 返回 `HashMap` 中所有 `key` 组成的集合视图。
- `values()`: 返回 `HashMap` 中存在的所有 `value` 值。
- `merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction)`: 如果 `key` 不存在或与 `null` 关联，则将其与非 `null` 关联值（如果提供）关联。否则，用 remappingFunction 替换现有值。
- `compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction)`: 尝试使用给定的 remappingFunction 根据键和当前值（如果存在）计算新值。
- `computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction)`: 如果指定的键尚未与值关联（或映射到 `null`），则尝试计算其值，并将其与该键关联。
- `computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction)`: 如果指定的键已与某个值关联，则尝试计算其新值。

## ArrayList常用方法

### 增删改查与集合操作

- **`add(E element)`**: 将元素添加到 `ArrayList` 的末尾。
- **`add(int index, E element)`**: 在 `ArrayList` 的指定位置插入元素。
- **`addAll(Collection<? extends E> c)`**: 将指定集合中的所有元素添加到 `ArrayList` 的末尾。
- **`addAll(int index, Collection<? extends E> c)`**: 在指定位置插入指定集合中的所有元素。
- **`remove(Object o)`**: 移除 `ArrayList` 中第一个匹配指定元素的 `Object`。
- **`remove(int index)`**: 移除 `ArrayList` 中指定索引处的元素，并返回被移除的元素。
- **`removeAll(Collection<?> c)`**: 移除 `ArrayList` 中包含在指定集合中的所有元素。
- **`retainAll(Collection<?> c)`**: 仅保留 `ArrayList` 中也包含在指定集合中的元素（交集）。
- **`clear()`**: 移除 `ArrayList` 中的所有元素。
- **`set(int index, E element)`**: 用指定元素替换 `ArrayList` 中指定位置的元素。
- **`subList(int fromIndex, int toIndex)`**: 返回 `ArrayList` 指定范围内的视图（包含 `fromIndex`，不包含 `toIndex`）。

### 查询与判断

- **`get(int index)`**: 返回 `ArrayList` 中指定索引处的元素。
- **`indexOf(Object o)`**: 返回 `ArrayList` 中指定元素第一次出现的索引；如果不存在，则返回 -1。
- **`lastIndexOf(Object o)`**: 返回 `ArrayList` 中指定元素最后一次出现的索引；如果不存在，则返回 -1。
- **`contains(Object o)`**: 判断 `ArrayList` 中是否存在指定的元素。
- **`containsAll(Collection<?> c)`**: 检查 `ArrayList` 是否包含指定集合中的所有元素。
- **`isEmpty()`**: 判断 `ArrayList` 是否为空。
- **`size()`**: 返回 `ArrayList` 中元素的数量。

### 转换与排序

- **`toArray()`**: 将 `ArrayList` 转换为一个 Object 类型的数组。
- **`toArray(T[] a)`**: 将 `ArrayList` 转换为一个指定类型的数组。
- **`sort(Comparator<? super E> c)`**: 根据指定的 `Comparator` 对 `ArrayList` 中的元素进行排序。
- **`subList().sort()`**: (配合 `subList` 使用) 对 `ArrayList` 中指定范围的元素进行排序。

### 其他

- **`clone()`**: 复制一份 `ArrayList`。
- **`toString()`**: 将 `ArrayList` 转换为字符串表示形式。
- **`ensureCapacity(int minCapacity)`**: 增加 `ArrayList` 的容量，以确保它可以至少容纳指定数量的元素。
- **`trimToSize()`**: 将 `ArrayList` 的容量缩减到其当前大小。
- **`removeIf(Predicate<? super E> filter)`**: 移除满足指定条件的元素。
- **`forEach(Consumer<? super E> action)`**: 遍历 `ArrayList` 中的每一个元素并执行指定操作。

## 队列和栈

https://blog.csdn.net/BaiHang111/article/details/121285598?fromshare=blogdetail&sharetype=blogdetail&sharerId=121285598&sharerefer=PC&sharesource=SongWhizz&sharefrom=from_link

```java
Deque<Integer> stack = new ArrayDeque<>();//双端队列的线性实现
Deque<Integer> queue = new LinkedList<>();//双端队列的链式实现
```

```java
public class Test3 {
    public static void main(String[] args) {
        // 队列
        Deque<Integer> deque = new LinkedList<>();
        deque.add(1);
        deque.add(2);
        deque.add(3);
        System.out.println(deque.poll());
        System.out.println(deque.poll());
        System.out.println(deque.poll());
        System.out.println("____________________");

        // 栈
        Deque<Integer> stack = new LinkedList<>();
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
```

## 异或运算

题目：https://leetcode.cn/problems/single-number/solutions/242211/zhi-chu-xian-yi-ci-de-shu-zi-by-leetcode-solution/?envType=study-plan-v2&envId=top-100-liked

+ 任何数和 0 做异或运算，结果仍然是原来的数，即 a⊕0=a。
+ 任何数和其自身做异或运算，结果是 0，即 a⊕a=0。
+ 异或运算满足交换律和结合律，即 a⊕b⊕a=b⊕a⊕a=b⊕(a⊕a)=b⊕0=b。

## 题解

### 实现Trie（前缀树）

### 课程表2

```java
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        int[] ans = new int[numCourses];
        List<List<Integer>> adjClasses = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adjClasses.add(new ArrayList<>());
        }

        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0];
            int preCourse = prerequisite[1];
            inDegree[course]++;
            adjClasses.get(preCourse).add(course);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0){
                queue.add(i);
            }
        }

        int cnt = 0;
        while (!queue.isEmpty()){
            int course = queue.poll();
            inDegree[course]--;
            ans[cnt++] = course;
            List<Integer> nextCourses = adjClasses.get(course);
            for (Integer nextCourse : nextCourses) {
                inDegree[nextCourse]--;
                if (inDegree[nextCourse] == 0){
                    queue.add(nextCourse);
                }
            }
        }
        if (cnt == numCourses){
            return ans;
        }
        return new int[0];
    }
}
```

### 找到最终安全状态

方法：dfs+三色标记法	或者	拓扑排序

**拓扑排序**

```java
package tuopuOrder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class SafeTuopu {

    public List<Integer> eventualSafeNodes(int[][] graph){

        int n = graph.length;
        List<List<Integer>> reverseGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            reverseGraph.add(new ArrayList<>());
        }

        int[] inDegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int y : graph[i]) {
                reverseGraph.get(y).add(i);
            }
            inDegree[i] = graph[i].length;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < inDegree.length; i++) {
            if (inDegree[i] == 0){
                queue.add(i);
            }
        }

        while (!queue.isEmpty()){
            int pre = queue.poll();
            for (Integer next : reverseGraph.get(pre)) {
                if (--inDegree[next] == 0){
                    queue.add(next);
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0){
                ans.add(i);
            }
        }
        return ans;
    }
}
```

**dfs+三色标记法**

```java
package tuopuOrder;

import java.util.ArrayList;
import java.util.List;

public class SafeTuopu2 {

    public List<Integer> eventualSafeNodes(int[][] graph){
        int n = graph.length;
        int[] color = new int[n];
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (safe(graph, color, i)){
                ans.add(i);
            }
        }
        return ans;
    }

    private boolean safe(int[][] graph, int[] color, int i) {
        if (color[i] > 0){
            return color[i] == 2;
        }
        color[i] = 1;
        for (int next : graph[i]) {
            if (!safe(graph, color, next)){
                return false;
            }
        }
        color[i] = 2;
        return true;
    }
}
```

## Arrays.sort()

+ 默认是升序排序

  ```java
  int[] arr = new int[]{2,5,8,9,6,1};
  Arrays.sort(arr);
  ```

+ 数组的部分排序

  ```java
  int[] arr = new int[]{5,4,3,2,1};
  Arrays.sort(arr,1,4);
  ```

+ 降序排序

  ```java
  Arrays.sort(arr, new Comparator<Integer>()
          {
  			@Override
  			public int compare(Integer o1, Integer o2) {
  				return o2-o1;
  			}
  		});
  ```

## list转换为int[]的三种方法



+ 循环赋值

  ```java
  		List<Integer> list = new ArrayList<>();
          list.add(1);
          list.add(2);
          list.add(3);
          int[] res = new int[list.size()];
          for(int i = 0; i < list.size(); i++){
          	res[i] = list[i];
          }
  ```

+ 通过泛型实现转换

  ```java
  		List<Integer> list = new ArrayList<>();
          list.add(1);
          list.add(2);
          list.add(3);
          Integer[] res = new Integer[list.size()];
          res = list.toArray(res);
  ```


## 函数问题

### List.of()

```java
List<List<Integer>> ans = new ArrayList<>();
ans.add(List.of(1));
```

执行后的结果：ans = [[1]]

### Arrays.asList()



## 牛客

### 多组_A+B_EOF形式

```
import java.util.Scanner;

// 注意类名必须为 Main, 不要有任何 package xxx 信息
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // 注意 hasNext 和 hasNextLine 的区别
        while (in.hasNextInt()) { // 注意 while 处理多个 case
            int a = in.nextInt();
            int b = in.nextInt();
            System.out.println(a + b);
        }
    }
}
```

### 走迷宫

```java
import java.io.*;
import java.util.*;

public class Main {
    static int n, m, x2, y2, minLen = 0;
    static int[] dx = {0, 0, 1, -1}, dy = {1, -1, 0, 0};
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(System.out));
        String[] s1 = in.readLine().split(" ");
        n = Integer.parseInt(s1[0]);
        m = Integer.parseInt(s1[1]);
        String[] s2 = in.readLine().split(" ");
        int x1 = Integer.parseInt(s2[0]) - 1;
        int y1 = Integer.parseInt(s2[1]) - 1;
        x2 = Integer.parseInt(s2[2]) - 1;
        y2 = Integer.parseInt(s2[3]) - 1;
        char[][] grid = new char[n][m];
        for (int i = 0; i < n; i++) {
            grid[i] = in.readLine().toCharArray();
        }
        if (grid[x1][y1] != '.' || grid[x2][y2] != '.') {
            System.out.println(-1);
            return;
        }
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0, x1, y1});
        while (!queue.isEmpty()) {
            int[] poll = queue.poll();
            int step = poll[0], x = poll[1], y = poll[2];
            if (x == x2 && y == y2) {
                System.out.println(step);
                return;
            }
            for (int i = 0; i < 4; i++) {
                int xx = x + dx[i];
                int yy = y + dy[i];
                if (check(grid, xx, yy)) {
                    queue.add(new int[]{step + 1, xx, yy});
                    grid[xx][yy] = '/';
                }
            }
        }
        System.out.println(-1);
    }

    private static boolean check(char[][] grid, int x, int y) {
        if (x < 0 || x >= n || y < 0 || y >= m || grid[x][y] != '.') return false;
        return true;
    }

}
```

### 重排链表

https://www.nowcoder.com/practice/3d281dc0b3704347846a110bf561ef6b?tpId=196&tqId=37046&rp=1&sourceUrl=%2Fexam%2Foj%3FquestionJobId%3D10%26subTabName%3Donline_coding_page&difficulty=undefined&judgeStatus=undefined&tags=&title=





## 推荐学习路线

灵神推荐学习路线：二叉树递归 -> 回溯 -> 记忆化搜索 -> 递推





