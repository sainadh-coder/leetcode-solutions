class Solution {
    public String reformatDate(String date) {
        String p = "";
        String q = "";
        String r = "";
        int first = date.indexOf(' ');
        int second = date.indexOf(' ', first + 1);
        p = date.substring(0, first);
        q = date.substring(first + 1, second);
        r = date.substring(second + 1);
        p = p.substring(0, p.length() - 2);
        if(q.equals("Jan")) q = "01";
        else if(q.equals("Feb")) q = "02";
        else if(q.equals("Mar")) q = "03";
        else if(q.equals("Apr")) q = "04";
        else if(q.equals("May")) q = "05";
        else if(q.equals("Jun")) q = "06";
        else if(q.equals("Jul")) q = "07";
        else if(q.equals("Aug")) q = "08";
        else if(q.equals("Sep")) q = "09";
        else if(q.equals("Oct")) q = "10";
        else if(q.equals("Nov")) q = "11";
        else if(q.equals("Dec")) q = "12";
        if(p.length() == 1) {
            p = "0" + p;
        }
        return r + "-" + q + "-" + p;
    }
}