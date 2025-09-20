// Night at Koonung Game

import scenarioZeroAnswer
import kotlin.random.Random


// Game Parameters

var userName = ""
val validAnswers = setOf("a","b","c","d")

var scenarioZeroAnswer = ""
var scenarioOneAAnswer = ""
var scenarioTwoBAnswer = ""
var scenarioTwoCAnswer = ""

val randomNumber = (0..100).random()


// Answer validation functions
fun validateName(name: String): Boolean = !name.any {it.isDigit()}

fun validateAnswer(answer: String): Boolean {
    return answer in validAnswers
}


// Answer validation message
fun invalidAnswerMessage(): String {
    val invalidMessage = "That is not a valid answer. Please choose from one of the options"
    return invalidMessage
}



// Scenario Branches
fun scenarioZero() {
    println("\n\nWe begin our story on a cold winters night in Balwyn 2015.... \n" +
            "It's 10PM, and you are driving your 1998 Honda as it slowly comes to a stop on the side of Gardenia Rd... \n"
            + "This is your destination for tonight...the legendary park reserve known as Koonung Trail...\n" +
            "You stare out the window into the vast fields beside you... nothing but darkness out there... \n" +
            "The full moon shines with a haunting energy over the park..." +
            "\nOut in the distance, you see the subtle orange flicker of a BIC lighter... \n" +
            "\nThe boys are here... \n")

    do {println("\nDo you dare enter the Reserve? \n A. Enter with bravery \n B. Drive home in fear")
        scenarioZeroAnswer = readln().lowercase()
        if (!validateAnswer(scenarioZeroAnswer) || scenarioZeroAnswer == "c" || scenarioZeroAnswer == "d") {println(invalidAnswerMessage())}
    } while (!validateAnswer(scenarioZeroAnswer) || scenarioZeroAnswer == "c" || scenarioZeroAnswer == "d")

}


fun scenarioOneA() {
    println("\nYou turn the ignition off <click>, and step out into the frigid night air...\n" +
            "You make your way slowly into the reserve and begin walking down the old dirt road towards the Gazebo...\n" +
            "The moonlight flickers through the trees as you make your way deeper into the park. The sound of your Adidas Ultraboosts crunching against the gravel beneath you.\n" +
            "As you get closer to the light in the distance, you hear a faint sound begin to play in your ears..\n" +
            "\n" +
            "It’s the drake pound cake instrumental...\n" +
            "\n" +
            "You open the squeaky wire fence door and make your way towards the Gazebo.\n" +
            "The smell of weed enters your lungs as you vaguely make out the silhouettes of the boys sitting around a wooden table...\n" +
            "\n" +
            "It is too dark to recognize their faces, but you greet each of them individually with a handshake.\n\n" +
            "There is a big glass bong on the middle of the table, next to a large metal grinder filled with ground up weed.\n" +
            "You take a quick glance, as you take your seat at the end of the table...\n\n" +
            "Your ass has barely touched the bench, when suddenly..you hear some fateful words from one of the boys..\n" +
            "\n" +
            "You don’t recognize who it is at first but he sounds blazed as fuck and barely able to speak coherently. He speaks unusually slowly and sounds mildly retarded due to how many cones hes had. \nIt’s Paul. \n" +
            "\n" +
            "”Yo ${userName.capitalize()} have an entry cone” he says.\n" +
            "He places the bong on the table in front of you, as the rest of the boys look at you...waiting for your response....")

    do {println("\nHow will you respond?... \n A. ”Nah i'm g, not seshing tonight” \n B. ”Is everyone else seshing?” \n C. <Enter the Rotation> ")
        scenarioOneAAnswer = readln().lowercase()
        if (!validateAnswer(scenarioOneAAnswer) || scenarioOneAAnswer == "d") {println(invalidAnswerMessage())}
    } while (!validateAnswer(scenarioOneAAnswer) || scenarioOneAAnswer == "d")
}


fun scenarioOneB() {
    println("\nYou begin to realize this whole situation is a bit too cooked. What if those aren't your boys and it's actually the cops?\n\nYour paranoia gets the best of you and you decide to drive back home.\n" +
            "Maybe another night...\n\n\nThe End.")
}


fun scenarioTwoA() {
    println("\nYou have said no to the sesh and decided to stay sober….\n" +
            "The boys all respect your decision. You expected some pushback, but the boys are all enlightened and have transcended the need to peer pressure. There are no negative consequences.\n" +
            "\n" +
            "Paul replies in a slightly disappointed “Ye true”, and begins to fill up the cone for himself. The rotation continues without you..." +
            "\n\n" +
            "The End.")
}


fun scenarioTwoB() {
    println("\n”Yeah everyone's had an entry cone” says Paul.\n\n" + "You aren't sure if he's fucking with you, but theres no way to know at this point...")

    do {println("\nHow will you respond?... \n A. ”Nah i'm g, not seshing tonight” \n B. <Enter the Rotation> ")
        scenarioTwoBAnswer = readln().lowercase()
        if (!validateAnswer(scenarioTwoBAnswer) || scenarioTwoBAnswer == "c" || scenarioTwoBAnswer == "d") {println(invalidAnswerMessage())}
    } while (!validateAnswer(scenarioTwoBAnswer) || scenarioTwoBAnswer == "c" || scenarioTwoBAnswer == "d")
}


fun scenarioTwoC() {
    println("\nYou pick up the billy from the table and start to fill it with buds. Paul watches you with his bloodshot eyes as you fill up the cone... " +
            "The cold night wind blows around you... \nYou are now faced with a choice that will determine the fate of your night…..how much do you fill up the cone?")
    do {println("\nFill up the cone... \n A. Quarter cone <0% chance of greening> \n B. Half cone <10% chance of greening> \n C. Full cone <35% chance of greening> \n D. Full cone + Keef <70% chance of greening> ")
        scenarioTwoCAnswer = readln().lowercase()
        if (!validateAnswer(scenarioTwoCAnswer)) {println(invalidAnswerMessage())}
    } while (!validateAnswer(scenarioTwoCAnswer))


}


fun scenarioThreeA() {
    println("You decide to play it safe and only fill up a quarter cone. You've got nothing to prove, and you don't want to fuck up your REM sleep tonight. \nYou flick the lighter on and attempt to rip the cone....")
    println("You barely feel it, but it's enough to give you a light buzz. In your high functioning state, " +
            "you pick up the cards and decide to join a round of thirteen.\n\nCongratulations. You have beaten the game and earned the title of 'Tricky Mac'")
}


fun scenarioThreeB() {
    println("You think of the wise words of the Buddha and decide to take the middle path. \nYou grab the buds and fill up a half cone. It's going to be a long night, and this is only an entry after all....\nYou flick " +
            "the lighter on and attempt to rip the cone.... ")
    if (randomNumber >= 10) {
        println("\n\nSUCCESS! You manage to rip the cone in one go. You feel pretty cooked, but still g. You pass the bong along and the rotation continues. \n\nCongratulations. You have beaten the game and earned the title of 'Neelesh'")
    } else {println("\n\nThe world begins to spin around you as you realize you've fucked up. You are greening hard....\n”Mega dude” you hear Devin say as you slowly fade from consciousness..\n\nYour soul has been taken by the spirit of " +
            "Koonung....Game Over.")
}}


fun scenarioThreeC() {
    println("You close your eyes and envision the BongLord. “I'm da bonglord“ echoes through your mind..\nIf that cunt can smoke 4 cones and drink the bongwater, the least you could do is a full cone.\nYou feel a surge of " +
            "deep inspiration as you flick the lighter on and attempt to rip the cone...")
    if (randomNumber >= 35) {
        println("\n\nSUCCESS! You manage to rip the entire cone in one go. You feel extremely cooked but you know you've done the right thing." +
                "\n”True, nice” you hear Paul say as you pass the bong along.\n\nCongratulations. You have beaten the game and earned the title of 'Mike Nolan'")
    } else {println("\n\nThe world begins to spin around you as you realize you've fucked up. You are greening hard....\n”Mega dude” you hear Devin say as you slowly fade from consciousness..\n\nYour soul has been taken by the spirit of " +
            "Koonung....Game Over.")}
}


fun scenarioThreeD() {
    println("\nPauls korean eyes widen. “Jesus”.\n" +
            "A full cone + keef is fucked for an entry cone, and honestly completely unnecessary. You decide to do it anyway because it’s 2015, you are 20 years old, and your brain hasn’t fully developed. \n" +
            "”Yeah dude” you reply.\n" +
            "\n" +
            "You feel the spirit of the BongLord flow through you as you flick the lighter on and attempt to rip the cone....")
    if (randomNumber >= 60) {
        println("\n\nSUCCESS! You manage to rip the entire cone and keef in one giant inhalation. Time begins to slow down as you forget where you are. You can't feel your body, but you can feel that sweet feeling of success" +
                "\n”Jesus ${userName.capitalize()}, you are a mega unit” you hear Devin say as you pass the bong along.\n\nCongratulations, you have beaten the game and earned the title of 'Willie Nelson'")
    } else { println("\n\nThe world begins to spin around you as you realize you've fucked up. You are greening hard....\n”Mega dude” you hear Devin say as you slowly fade from consciousness..\n\n" +
            "Your soul has been taken by the spirit of " +
            "Koonung....Game Over.")}

}












fun main() {
    println("\nWelcome to the Night at Koonung..\n")


    do {
        println("Please enter your name:")
        userName = readln()
            if(!validateName(userName)) {
                println("Your name cannot contain a number!\n")
                }
    } while(!validateName(userName))

    // Scenario 0 -> 1A / 1B. Entering Koonung or not
    scenarioZero()
    when (scenarioZeroAnswer) {
        "a" -> scenarioOneA()
        "b" -> scenarioOneB()
    }

    // Scenario 1A -> 2A / 2B / 2C. Accepting the Sesh or not
    when (scenarioOneAAnswer) {
        "a" -> scenarioTwoA()
        "b" -> scenarioTwoB()
        "c" -> scenarioTwoC()
    }

    // Scenario 2B / 2C -> 3A / 3B / 3C / 3D. Filling up the cone & Seshing
    when (scenarioTwoBAnswer) {
        "a" -> scenarioTwoA()
        "b" -> scenarioTwoC()
    }

    when(scenarioTwoCAnswer) {
        "a" -> scenarioThreeA()
        "b" -> scenarioThreeB()
        "c" -> scenarioThreeC()
        "d" -> scenarioThreeD()

    }












}