class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int largest=-1;
        int secondLargest=-1;
        for(int i=0;i<n;i++)
        {
            char b=s.charAt(i);
            if(Character.isDigit(b))
            {
                int c=b-'0';
                if(c>largest)
                {
                    secondLargest=largest;
                    largest=c;
                }
                else if(c>secondLargest &&c<largest)
                    secondLargest=c;
                }
            }
        return secondLargest;
        }
    }