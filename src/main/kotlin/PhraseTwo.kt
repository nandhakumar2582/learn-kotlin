import kotlin.math.log

class PhraseTwo{

    //Nullability
    fun nullability(){
        val text:String? = null
        println(text)
        println(text?.length)
        println(text?.length ?: 0)
        println(text!!.length)

    }


    //Functions
    fun sayHello(name: String, age: Int){
        println("Hello $name! Your age is $age")
    }

    fun add(a:Int, b:Int): Int{
        return a+b
    }

    fun sub(a:Int,b:Int)= a-b

    fun mul(a:Int=2,b:Int=5)= a*b

    fun addAll(vararg a:Int){
        var result = 0

        a.forEach { println(it) }

        a.forEach {num->println(num) }

        for(i in a){
            result+=i
        }
        println(result)
    }


    //Loops
    fun loops(){
        for(i in 1..10){
            print(i)
        }
        println()
////////////////////////////////////////
        for(i in 1 until 10){
            print(i)
        }
        println()
/////////////////////////////////////////////
        for(i in 10 downTo 1 step 2){
            print(i)
        }
        println()
///////////////////////////////////////////////
        var number = 0
        while (number<10){
            number++
            if(number==5)
                continue
            print(number)
        }
        println()
////////////////////////////////////////////////
        var number2 = 0
        do{
            if(number2==1)
                break
            print(number2)
            number2++
        } while (number2<3)
        println()
/////////////////////////////////////////////////
        for(i in 1..10){
            if(i in 3..5){
                continue
            }
            print(i)
        }
        println()
/////////////////////////////////////////////////
          for(i in 1..10){
              println(i)
              for (j in 11..20){
                  println(j)
              }
              println()
          }
    }

    //Arrays
    fun arrays(){
        val names: Array<String> = arrayOf("Naruto", "Sasuke", "Spidey")
        val numbers = arrayOf(1, 2, 3, "Batman")
        println(names[0])
        names[0] = "Itachi"
        println(names.size)

        for(i in names){
            print(i)
        }

        for(i in numbers){
            if(i is Int){
                print(i)
            }
        }
    }
}