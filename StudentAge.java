import java.util.*;
class Dup
{
            public ArrayList<Integer> removedupArr(ArrayList<Integer> list)
            {
                     ArrayList<Integer> pureList = new ArrayList<>();
                    for(Integer age:list)
                    {
                             if(!pureList.contains(age))
                             {
                                     pureList.add(age);
                             }
                    }
                    return pureList;
            }
            public LinkedList<Integer> removeduplink(LinkedList<Integer> link)
            {
                     LinkedList<Integer> pureLink = new LinkedList<>();
                    for(Integer age:link)
                    {
                             if(!pureLink.contains(age))
                             {
                                     pureLink.add(age);
                             }
                    }
                    return pureLink;
            }
}
class StudentAge
{
          public static void main(String args[])
          {
                   ArrayList<Integer> arrList = new ArrayList<>();
                   LinkedList<Integer> linkList = new LinkedList<>();
                   Scanner sc = new Scanner(System.in);
                   int age;
                   System.out.println("Enter ages of students(-1 to stop)");
                   do{
                       age = sc.nextInt();
                       if(age!=-1)
                       {
                            arrList.add(age);
                            linkList.add(age);
                       }
                   }while(age!=-1);
                  
                   System.out.println("Array List:"+arrList);
                   System.out.println("Linked List:"+linkList);

                    //searching
                   int search;
                   System.out.println("Enter the age you want to check:");
                   search = sc.nextInt();
                   boolean res1 = arrList.contains(search);
                   //boolean res2 = linkList.contains(search);
                   if(res1)
                   {
                         System.out.println(search+" exists in ArrayList");
                   }
                   
                   else
                   {
                         System.out.println(search+" not exists in ArrayList");
                   }
                   int i = 0,flag = 0;
                   for(Integer ele:linkList)
                   {
                           if(ele==search)
                           {
                                flag = 1;
                                System.out.println(search+" is found in LinkedList at "+i);
                                break;
                           }
                           i++;
                   }
                   if(flag==0)
                   {
                         System.out.println(search+" not exists in LinkedList");
                   }

                   //removing duplicates
                   Dup obj = new Dup();
                   arrList = obj.removedupArr(arrList);
                   linkList = obj.removeduplink(linkList);
                   
                   System.out.println("ArrayList after removing dup"+arrList);
                   System.out.println("LinkedList after removing dup"+linkList);
                     
          }
}