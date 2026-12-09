/**
 * @param {string} s
 * @param {string} t
 * @return {character}
 */
var findTheDifference = function(s, t) {
    let s1=s.split("").sort().join("");
    let t1=t.split("").sort().join("");
    let i=0,j=t1.length;
    while(i<j){
        if(s1[i]!=t1[i]){
            return t1[i];
        }
        i++;
    }
    return ""
    
};