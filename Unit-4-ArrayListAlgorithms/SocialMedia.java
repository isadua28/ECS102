// SocialMedia
// __________________________
// - posts : ArrayList<String>
// _______________________________________
// + SocialMedia(filename : String) 1pts
// + postsWithLength(minLength : int) : int 2pt
// + postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
// + main(args : String[]) : void 5pts
// ______________________________________________________
// postsWithLength(minLength: int): int
// Find the hashtag that is min  certain length
// postsWithHashtag(hashtag: String): ArrayList<String>  
// Find all posts that contain a specific hashtag.

import java.util.ArrayList; 
public class SocialMedia{
    private ArrayList<String> posts; 
    public SocialMedia(String filename){
        posts=FileOperator.getStringData(filename); 
    }
    public int postWithLength(int minLength){
        int count = 0;
        // for (int i=0; i<posts.size(); i++){
        //     String post = posts.get(i);
        //     if (post.length()>=minLength){
        //         count++; 
        //     }
        // }
        for (String p:posts){
            if (p.length() > minLength){
                count++; 
            }
        }
        return count; 
    }

    public ArrayList<String> postsWithHashtag(String hashtag) {
        ArrayList<String> list = new ArrayList<>();
            for(String p:posts){
                if(p.indexOf(hashtag)!=-1){
                    list.add(p); 
                }
            }
        return list; 
    }

    public static void main(String[] args){
        SocialMedia s1 = new SocialMedia("sample1.txt"); 
        System.out.println(s1.postWithLength(25)); 
    }
}