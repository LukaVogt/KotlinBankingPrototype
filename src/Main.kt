//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import kotlin.math.pow

fun main() {
    val myList = mutableListOf<Double>()
    //Username

    println("Enter Username")

    val userName = readln()
    println("Username is: $userName")

    //Starting budget

    println("Whats your starting budget?")

    var myBudget = readln().toDouble()

    while(myBudget <= 0){
        println("Error, number needs to be positive!")
        myBudget = readln().toDouble()

        if(myBudget > 0){
            break
        }
    }
    println()

    println("How much Cash do you have?")

    var myCash = readln().toDouble()

    while(myCash <= 0){
        println("Error, number needs to be positive!")
        myCash = readln().toDouble()

        if(myCash > 0){
            break
        }
    }
    println()

    println("Your starting budget is $myBudget € and you have $myCash € in Cash")


    var menu = 0


    while(menu != 6){

        //Menu

        println("MENU")
        println()
        println("Please type in the number of the task you want to do")
        println()
        println("1. Deposit")
        println("2. Withdraw")
        println("3. View Bankaccount")
        println("4. look into your pocket")
        println("5. Transaction historie")
        println("6. Cancel")

         menu =readln().toInt()
        println()

        //Logic

        if(menu == 1){
            println("Whats the amount you want to deposit?")
            var depositAmount = readln().toDouble()

            if(depositAmount <= myCash){

                myBudget += depositAmount
                myCash -= depositAmount
                myList.add(depositAmount)
                println("Alright, your new balance is $myBudget")

            }else{
                println("You dont have enough Cash")
            }


        }
        if(menu == 2){
            println("Whats the amount you want to withdraw?")
            var withdrawAmount = readln().toDouble()

            if (withdrawAmount <= myBudget){

                myBudget -= withdrawAmount
                myCash += withdrawAmount
                myList.add(-withdrawAmount)
                println("Alright,your balance now is $myBudget€ and you have $myCash€ in cash")

            }else{
                println("your too broke")
            }


        }
        if(menu == 3){
            println("Your balence is $myBudget")

        }
        if(menu == 4){
            if(myCash <= 50){
                println("Dang, im broke, i only got $myCash bucks man")

            }else if(myCash > 50 && myCash < 150){
                println("Ok, i have $myCash€, thats not too bad")

            }else if(myCash > 150){
                println("Yes! Work has been paying off, i got $myCash€ in my pocket!")

            }
        }
        if(menu == 5){
            println(myList)



        }
        if(menu == 6){
            println("Bye!")
            break
        }
    }



}