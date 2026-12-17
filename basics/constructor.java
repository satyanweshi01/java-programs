public class constructor{
    public static void main(String args[]){
        jkflipflop jk1 = new jkflipflop(1,1);
        System.out.println(jk1.ff_output());
        jk1.ff_input(1,1);
        System.out.println(jk1.ff_output());
        jk1.ff_input(1,1);
        System.out.println(jk1.ff_output());
        jk1.ff_input(1,1);
        System.out.println(jk1.ff_output());
    }
}
public class jkflipflop{
    int j_input;
    int k_input;
    int prev_state = 0;
    int curr_state = 0;

    jkflipflop(int j_input, int k_input){
        this.j_input = j_input;
        this.k_input = k_input;
    }
    void ff_input(int j_input, int k_input){
        this.j_input = j_input;
        this.k_input = k_input;
    }
    int ff_output(){
        if (this.j_input == 1 & this.k_input == 1) 
        {
            this.curr_state = (this.prev_state == 0?1:0);
        }
        if (this.j_input == 0 & this.k_input == 0) 
        {
            this.curr_state = this.prev_state;
        }
        if (this.j_input == 0 & this.k_input == 1) 
        {
            this.curr_state = 0;
        }
        if (this.j_input == 1 & this.k_input == 0) 
        {
            this.curr_state = 1;
        }
        this.prev_state = this.curr_state;
        return this.curr_state;
    }
}
