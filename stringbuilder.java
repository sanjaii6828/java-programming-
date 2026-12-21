public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("java programming");
        sb.append(" language");
        System.out.println(sb);

        sb.insert(0,"A ");
        System.out.println(sb);
        sb.replace(2,6,"C++");
        System.out.println(sb);
        sb.delete(2,5);
        System.out.println(sb);
        sb.deleteCharAt(1);
        System.out.println(sb);
        sb.setCharAt(0,'a');
        System.out.println(sb);
        sb.charAt(1);
        System.out.println(sb);
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        sb.reverse();
        System.out.println(sb);

    }
}












//Operation	        Method	                        Description
//Add to end	    sb.append(str)                  Adds text, numbers, or characters to the end.
//Insert at index	sb.insert(index, str)	        Inserts text at a specific index and shifts existing characters right.
//Replace range	    sb.replace(start, end, str) 	Replaces characters from start up to end - 1 with str.
//Delete range	    sb.delete(start, end)	        Removes characters from start up to end - 1.
//Delete 1 char	    sb.deleteCharAt(index)	        Removes a single character at index.
//Reverse	        sb.reverse()	                Reverses the entire sequence in-place.
//Modify 1 char	    sb.setCharAt(index, ch)     	Replaces the single character at index with ch.
//Read 1 char	    sb.charAt(index)	            Returns the character at index.
//Extract part	    sb.substring(start, end)	    Returns a regular String from start to end - 1.
//Find index	    sb.indexOf(str)             	Returns the first index where str appears (-1 if not found).
//Check length  	sb.length()	                    Returns the current number of characters.
//Check capacity	sb.capacity()               	Returns the allocated buffer size (default starts at 16).
//ConverttoString	sb.toString()	                Converts the StringBuilder back into an immutable String.
//sb.setcharAt();
