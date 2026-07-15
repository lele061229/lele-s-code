package LeetCode83;

public class DeleteSameListNode {
    public static class Nodelist{
        private int value;
        private Nodelist next;
        private final Nodelist head = new Nodelist(-1,null);

        public Nodelist() {};
        public Nodelist(int value,Nodelist next){
            this.value=value;
            this.next=next;
        }

        public Nodelist addFirst(int value){
            Nodelist add=new Nodelist(value,head.next);
            head.next=add;
            return add;
        }
        public Nodelist findNodeByIndex(int index){
            int i=0;
           for(Nodelist p=head.next;p!=null;p=p.next,i++){
               if(p.value==value){
                   return p;
               }
               return null;
           }

            return null;
        }
        public Nodelist insert(int index,int value){
            Nodelist prev=findNodeByIndex(index-1);
            Nodelist added=new Nodelist(value,prev.next);
            prev.next=added;
            return added;
        }
        public Nodelist delete(int value){
            Nodelist prev=findNodeByIndex(value);
            Nodelist removed=prev.next;
            prev.next=removed.next;
            return removed;
        }
        public int getlength(Nodelist p){
            int i=0;
            for( p=head.next;p!=null;p=p.next){
                i++;
            }
            return i;
        }
//        public void deleteSameNode(){
//            Nodelist p;
//            p = head;
//            int getlength = getlength(p);
//            int i=0;
//            int j=0;
//            int[]arr=new int[getlength];
//            for( p=head;p!=null;p=p.next,i++,j++){
//                arr[i]=p.value;
//                arr[j]=p.value;
//                if(arr[i]==arr[j]&&i!=j){
//                    Nodelist prev=findNode(j-1);
//                    Nodelist delete=new Nodelist(arr[j],prev.next);
//                    prev.next=delete.next;
//                }
//            }
//        }

        public void deleteSameNode(){
            Nodelist current=head.next;
            while(current!=null){
                Nodelist runner=current;
                while(runner.next!=null){
                    if(runner.next.value==current.value){
                        runner.next=runner.next.next;
                    }
                }
                current=current.next;
            }
        }

        public void print(){
            for(Nodelist p=head;p!=null;p=p.next){
                System.out.print(p.value+" ");
            }
            System.out.println();
        }





    }
}
