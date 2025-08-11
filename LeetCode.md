## 中序遍历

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

### 递归调用栈变化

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