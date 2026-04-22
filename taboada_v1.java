import static java.lang.IO.*;
void main() {
    int num = Integer.parseInt(readln("Digite o número"));
    for(int i = 1; i <= 10; i++){
        IO.println(i + " x " + num + " = " + (i*num));
    }


}