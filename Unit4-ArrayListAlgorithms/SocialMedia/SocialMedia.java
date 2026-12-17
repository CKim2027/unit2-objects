package SocialMedia;
import java.util.*;
import java.io.*;

public class SocialMedia {
    private ArrayList<String> posts;

    public SocialMedia(String filename){
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength){
        int count = 0;

        for(String post: posts){
            if(post.length() >= minLength){
                count++;
            }
        }
        
        return count;
    }

    public ArrayList<String> postsWithHashtag(String hashtag){
        ArrayList<String> result = new ArrayList<>();

        for (String post: posts){
            if (post.toLowerCase().indexOf(hashtag.toLowerCase())>=0){
                result.add(post);
            }
        }

        return result;
    }

    public static void main(String[] args){
        SocialMedia sample1 = new SocialMedia("sample1.txt");
        SocialMedia sample2 = new SocialMedia("sample2.txt");
        System.out.println(sample1.postsWithLength(50));
        System.out.println(sample1.postsWithLength(70));
        System.out.println(sample1.postsWithHashtag("Java"));
        System.out.println(sample2.postsWithLength(50));
        System.out.println(sample2.postsWithHashtag("Marvel"));
        System.out.println(sample2.postsWithHashtag("Endgame"));
    }
}
