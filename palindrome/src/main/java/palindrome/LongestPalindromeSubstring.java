package palindrome;

/*
 * An object which can be an integer value with or without 1/2 added.
 * We use this to 'point' to a palindrome center: A full integer value
 * points to a center located on a character, while a 'half' value points
 * to a center which is in between two values.
 */
class IntOrHalf {
	private int value;
	
	/*
	 * Creates a value representing a full integer
	 */
	public static IntOrHalf even(int i) {
		IntOrHalf result = new IntOrHalf();
		result.set(2*i);
		return result;
	}
	
	/*
	 * Creates a value representing an integer plus 1/2
	 */
	public static IntOrHalf odd(int i) {
		IntOrHalf result = new IntOrHalf();
		result.set(2*i+1);
		return result;
	}
	
	private int get() {
		return value;
	}
	
	private void set(int i) {
		value = i;
	}
	
	/*
	 * returns the sum of two objects
	 */
	public IntOrHalf sum(IntOrHalf other) {
		IntOrHalf result = new IntOrHalf();
		result.set(get()+other.get());
		return result;
	}
	
	/*
	 * returns the difference of two objects
	 */
	public IntOrHalf diff(IntOrHalf other) {
		IntOrHalf result = new IntOrHalf();
		result.set(get()-other.get());
		return result;
	}
	
	/*
	 * returns an integer value which is twice the represented value
	 * (Since the represented value is always an int or an int + 1/2,
	 * the returned value is always an int.)
	 */
	public int getX2() {
		return value;
	}
		
		
}

public class LongestPalindromeSubstring {
    
    public static String longestPalindromeSubstring(String s) {
    	if (s==null) throw new NullPointerException("Input may not be null.");
    	int n=s.length();
    	IntOrHalf j=IntOrHalf.even(-1); // center of a 0-length palindrome just left of the first character (if any)
    	int jLength = 0; // length of observed palindrome centered at j
    	IntOrHalf longestCenter = j; // centered on the first character in the string
    	int longestLength=jLength;
    	IntOrHalf k=IntOrHalf.odd(0); // points to the first character TODO what if there is no first character?
    	for (int i=1; i<n+1; i++) { // i indexes through s, with one extra step to ‘wrap up’
    		if (isViable(s, i, j)) {
    			if (isViable(s, i, k)) {
    				// don’t change j or k
    				jLength += 2;
    			} else {
    				// k has to jump ahead to the leftmost point in the 'ragged edge'
    				i = startOfRaggedEdge(i, j, k);
    				k = IntOrHalf.even(i);
    			}
    		} else {
    			// we have found the extent of j (and/or we at at the end of the string)
    			if (jLength>longestLength) {
    				longestCenter=j;
    				longestLength=jLength;
    			}
    			if (isViable(s, i, k)) {
    				// since k is still viable, all the viable centers beyond k are too
    				// we just shift k to the next viable center and shift j to k
    				IntOrHalf temp = k.sum(k.diff(j)); // TODO can new_k be greater than n-1?
    				j = k;
    				jLength += k.diff(j).getX2(); // TODO is this right?
    				k = temp;
    			} else {
    				// since k is not viable then nothing is.  We restart j and k 
    				// at the leftmost extent of the 'ragged edge'
    				j=i;
    				jLength = 1;
    				k=i+1/2;
    			}
    		} 
    	}

    }


    /**
     * 
     * @param s 'parent' string
     * @param rightExtent index of rightmost character viewed
     * @param center center of potential palindrome within s
     * @return Assuming isViable(s, rightExtent-1, center) is true, returns 
     * true iff the palindrome centered at 'center' is still viable
     * when considering the character at 'rightExtent'
     */
    public static boolean isViable(String s, int rightExtent, IntOrHalf center) {
    	int leftEndIndex = center.getX2()-rightExtent;
    	return rightExtent<s.length() && leftEndIndex>=0 && s.charAt(leftEndIndex)==s.charAt(rightExtent);
    }
    
    /**
     * 
     * @param i
     * @param j
     * @param k
     * @return the index of the last palindrome center before the 'ragged edge'
     */
    public static int startOfRaggedEdge(int i, IntOrHalf j, IntOrHalf k) {
    	// compute number of 'palindrome center steps' possible before reaching i
    	int n = (2*i-k.getX2())/(k.getX2()-j.getX2());
    	return k+n*(k-j);
    }
}
