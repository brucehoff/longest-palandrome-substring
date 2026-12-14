# longest-palandrome-substring


## Problem Statement
Given a character string, find the longest palindromic substring.

## Solution
The key insight to the O(n) time solution is the insight that if two palindromes overlap then the overlapping region must be a repeating pattern, that is, if a palindrome ...x... overlaps with a palindrome ...y... then the overlapping region must be of the form 
...SyS’xSyS’xSyS’xSy...
Where S’ is the reverse of S.  This is the only arrangement in which the substrings centered at x and at y can be symmetric (palindromic).  Further, no matter how many palindromes overlap there is a single ‘spatial period’ (smallest distance until the sequence begins repeating).

We find the longest palindromic substring in a single pass through the character string, left to right.  We adopt the following definitions:

Definitions
Index of a character:  i = 0,1,2, …, n-1 is the index of the characters in the input string of length n.
Center of a palindrome:  i = ½, 1, 1 ½, 2, …, n-1 is the center of a palindrome.  For example, abcba is centered at 2 while abccba is centered at 2 ½.  
Observation:  An observed palindrome is the palindromic substring of a palindrome contained within the part of the character string already observed. (A palindrome may extend beyond the observed part of the given character string.)
Viability:  As we index through the string, if the index of the currently examined character is i, the observed palindrome centered at j<i is viable iff it extends to i and, therefore the character at i+1 may make it even longer.

The algorithm
As we index through the string, left to right, we maintain two indices, each a palindrome center:
j:  The center of the leftmost viable palindrome
k:  The center of the first viable palindrome to the right of j.

We can make the following deductions:
The length of the observed palindrome centered at j is 2(i-j)+1
The observed palindrome at k is completely contained in the observed palindrome at j.  (Its length, 2(i-k)+1 is less than that of j.)
There are viable palindromes at j+a(k-j), for a = 0,1,2,... up to i, due to the spatial period noted in the “key insight” above.
There are no viable palindromes centered at any points beyond j besides those mentioned in the previous deduction.  If there were, then the spatial period would be smaller and k would not be the first viable palindrome after j.  (There would be at least one before k.)

