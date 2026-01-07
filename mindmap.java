import java.util.*;

public class DSAMindMapAll {

    /* =====================================================
       1. CONSTRAINTS + TYPE CASTING
       ===================================================== */
    static void constraints() {
        int a = (int) 1e9;
        long b = (long) 1e18;
        double d = 5.5;
        int x = (int) d;
    }

    /* =====================================================
       2. STRING / STRINGBUILDER
       ===================================================== */
    static void stringBuilderOps() {
        StringBuilder sb = new StringBuilder("abc");
        sb.append("d");
        sb.reverse();
        sb.deleteCharAt(0);
        sb.insert(1, 'x');
        String s = sb.toString();
    }

    /* =====================================================
       3. BINARY SEARCH (ALL VARIANTS)
       ===================================================== */
    static int binarySearch(int[] a, int t) {
        int l = 0, r = a.length - 1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (a[m] == t) return m;
            else if (a[m] < t) l = m + 1;
            else r = m - 1;
        }
        return -1;
    }

    static int floor(int[] a, int x) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (a[m] <= x) { ans = a[m]; l = m + 1; }
            else r = m - 1;
        }
        return ans;
    }

    static int ceil(int[] a, int x) {
        int l = 0, r = a.length - 1, ans = -1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (a[m] >= x) { ans = a[m]; r = m - 1; }
            else l = m + 1;
        }
        return ans;
    }

    static int sqrt(int n) {
        int l = 0, r = n, ans = 0;
        while (l <= r) {
            long m = (l + r) / 2;
            if (m * m <= n) { ans = (int)m; l = (int)m + 1; }
            else r = (int)m - 1;
        }
        return ans;
    }

    static int[] CNOZ(int[] a) {
        int c0=0,c1=0,c2=0;
        for(int x:a){
            if(x<0)c0++;
            else if(x==0)c1++;
            else c2++;
        }
        return new int[]{c0,c1,c2};
    }

    static int searchRotated(int[] a, int t) {
        int l=0,r=a.length-1;
        while(l<=r){
            int m=(l+r)/2;
            if(a[m]==t) return m;
            if(a[l]<=a[m]){
                if(a[l]<=t && t<a[m]) r=m-1;
                else l=m+1;
            } else {
                if(a[m]<t && t<=a[r]) l=m+1;
                else r=m-1;
            }
        }
        return -1;
    }

    /* =====================================================
       4. SET
       ===================================================== */
    static Set<Integer> unique(int[] a) {
        Set<Integer> set = new HashSet<>();
        for(int x:a) set.add(x);
        return set;
    }

    /* =====================================================
       5. MAP
       ===================================================== */
    static Map<Integer,Integer> freqMap(int[] a) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int x:a) map.put(x,map.getOrDefault(x,0)+1);
        return map;
    }

    /* =====================================================
       6. SUBARRAYS
       ===================================================== */
    static int countSubarrays(int n) {
        return n*(n+1)/2;
    }

    /* =====================================================
       7. TWO POINTERS
       ===================================================== */
    static boolean twoSumSorted(int[] a,int k){
        int l=0,r=a.length-1;
        while(l<r){
            int s=a[l]+a[r];
            if(s==k) return true;
            else if(s<k) l++;
            else r--;
        }
        return false;
    }

    /* =====================================================
       8. SLIDING WINDOW
       ===================================================== */
    static int longestSmallSum(int[] a,int k){
        int l=0,sum=0,ans=0;
        for(int r=0;r<a.length;r++){
            sum+=a[r];
            while(sum>k) sum-=a[l++];
            ans=Math.max(ans,r-l+1);
        }
        return ans;
    }

    static int countSmallSum(int[] a,int k){
        int l=0,sum=0,c=0;
        for(int r=0;r<a.length;r++){
            sum+=a[r];
            while(sum>k) sum-=a[l++];
            c+=r-l+1;
        }
        return c;
    }

    static int substrKDistinct(String s,int k){
        Map<Character,Integer> map=new HashMap<>();
        int l=0,c=0;
        for(int r=0;r<s.length();r++){
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            while(map.size()>k){
                char ch=s.charAt(l++);
                map.put(ch,map.get(ch)-1);
                if(map.get(ch)==0) map.remove(ch);
            }
            c+=r-l+1;
        }
        return c;
    }

    static long leetcode2141(int n,int[] b){
        long l=0,r=0;
        for(int x:b) r+=x;
        r/=n;
        while(l<=r){
            long m=(l+r)/2,p=0;
            for(int x:b) p+=Math.min(x,m);
            if(p>=m*n) l=m+1;
            else r=m-1;
        }
        return r;
    }

    /* =====================================================
       9. LINKED LIST
       ===================================================== */
    static class ListNode {
        int val; ListNode next;
        ListNode(int v){val=v;}
    }

    static ListNode mergeLL(ListNode a,ListNode b){
        ListNode d=new ListNode(0),c=d;
        while(a!=null&&b!=null){
            if(a.val<b.val){c.next=a;a=a.next;}
            else{c.next=b;b=b.next;}
            c=c.next;
        }
        c.next=(a!=null)?a:b;
        return d.next;
    }

    static boolean palindromeLL(ListNode h){
        ListNode s=h,f=h;
        while(f.next!=null&&f.next.next!=null){
            s=s.next; f=f.next.next;
        }
        ListNode r=reverse(s.next);
        while(r!=null){
            if(h.val!=r.val) return false;
            h=h.next; r=r.next;
        }
        return true;
    }

    static boolean cycleLL(ListNode h){
        ListNode s=h,f=h;
        while(f!=null&&f.next!=null){
            s=s.next; f=f.next.next;
            if(s==f) return true;
        }
        return false;
    }

    static ListNode reverse(ListNode h){
        ListNode p=null,c=h;
        while(c!=null){
            ListNode n=c.next;
            c.next=p; p=c; c=n;
        }
        return p;
    }

    /* =====================================================
       10. STACK / QUEUE / PQ / GREEDY
       ===================================================== */
    static int[] NGE(int[] a){
        int n=a.length; int[] r=new int[n];
        Stack<Integer> s=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty()&&s.peek()<=a[i]) s.pop();
            r[i]=s.isEmpty()?-1:s.peek();
            s.push(a[i]);
        }
        return r;
    }

    static void runningMedian(int[] a){
        PriorityQueue<Integer> l=new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> r=new PriorityQueue<>();
        for(int x:a){
            if(l.isEmpty()||x<=l.peek()) l.add(x);
            else r.add(x);
            if(l.size()>r.size()+1) r.add(l.poll());
            if(r.size()>l.size()) l.add(r.poll());
        }
    }

    static int activitySelection(int[] s,int[] e){
        int n=s.length,c=1,last=e[0];
        for(int i=1;i<n;i++){
            if(s[i]>=last){c++;last=e[i];}
        }
        return c;
    }

    /* =====================================================
       11. PREFIX SUM
       ===================================================== */
    static int[] prefix(int[] a){
        int[] p=new int[a.length];
        p[0]=a[0];
        for(int i=1;i<a.length;i++) p[i]=p[i-1]+a[i];
        return p;
    }

    /* =====================================================
       12. TREES (ALL VIEWS + LCA)
       ===================================================== */
    static class TreeNode{
        int val; TreeNode l,r;
        TreeNode(int v){val=v;}
    }

    static int diameter(TreeNode r){
        int[] d=new int[1];
        height(r,d); return d[0];
    }
    static int height(TreeNode r,int[] d){
        if(r==null) return 0;
        int l=height(r.l,d),h=height(r.r,d);
        d[0]=Math.max(d[0],l+h);
        return 1+Math.max(l,h);
    }

    static TreeNode LCA(TreeNode r,TreeNode a,TreeNode b){
        if(r==null||r==a||r==b) return r;
        TreeNode l=LCA(r.l,a,b), h=LCA(r.r,a,b);
        if(l!=null&&h!=null) return r;
        return l!=null?l:h;
    }

    /* =====================================================
       13. BIT MANIPULATION
       ===================================================== */
    static int akela(int[] a){
        int x=0; for(int i:a)x^=i; return x;
    }

    static boolean powerOf2(int n){
        return n>0&&(n&(n-1))==0;
    }

    /* =====================================================
       14. RECURSION
       ===================================================== */
    static int power(int a,int b){
        if(b==0) return 1;
        return a*power(a,b-1);
    }

    static void subsets(int i,int[] a,List<Integer> t){
        if(i==a.length) return;
        t.add(a[i]);
        subsets(i+1,a,t);
        t.remove(t.size()-1);
        subsets(i+1,a,t);
    }

    /* =====================================================
       15. RANGE QUERIES (DIFF ARRAY)
       ===================================================== */
    static int[] rangeUpdate(int n,int[][] q){
        int[] d=new int[n+1];
        for(int[] x:q){
            d[x[0]]+=x[2];
            if(x[1]+1<n) d[x[1]+1]-=x[2];
        }
        for(int i=1;i<n;i++) d[i]+=d[i-1];
        return d;
    }
}
