//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    VideoDaw video1 [] = new VideoDaw[10];
    int nVideoDaws = 0;

    String op = "";
    switch(op){
        case "1" -> {

            video1 [nVideoDaws] =  new VideoDaw("X12345678","mi casa 13",LocalDate.now());
            nVideoDaws++;
        }

        case "2" -> {
            if(video1 != null){

            }
        }


    }
}
