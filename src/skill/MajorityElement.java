package skill;

public class MajorityElement {


    public int majorityElement(int[] nums){
        int hosts = 0;
        int hp = 0;
        for (int num : nums) {
            if (hp == 0){
                hosts = num;
                hp = 1;
            }else {
                if (num == hosts){
                    hp += 1;
                }else {
                    hp -= 1;
                }
            }
        }
        return hosts;
    }

//    private static int mamajorityElement(int[] nums) {
//        int ans = 0;
//        int hp = 0;
//        for (int x : nums) {
//            if (hp == 0) { // x 是初始擂主，生命值为 1
//                ans = x;
//                hp = 1;
//            } else { // 比武，同门加血，否则扣血
//                hp += x == ans ? 1 : -1;
//            }
//        }
//        return ans;
//    }

}
