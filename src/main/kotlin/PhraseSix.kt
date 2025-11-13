import kotlin.concurrent.thread

class PhraseSix{
    //generics

    //in(contravariance) out(covariance)
    //reified is used to check the generic type at runtime
    //where T:class1,T:interface -> for two inheritance or (T:class1) -> for once inheritance

    inline fun <reified T> getSpecificTypes(list: List<Any>): List<T>{
        val specificList = mutableListOf<T>()
        for(element in list){
            if(element is T){
                specificList.add(element)
            }
        }
        return specificList
    }

    //Access modifiers

    //public --> Accessed everywhere
    //private --> Accessed only within that file
    //internal --> Accessed only within that module
    //protected(only used on property or function not on class) --> Visibility within the class and its subclasses

    //lambda functions

    fun lambdaFunction(){
        val lam = {a:Int,b:Int->a+b}
        print(lam)
    }

    fun add(a: Int, b: Int, action: (Int, Int) -> Int): Int{
        return action(a,b)
    }

    // with, also, apply, run, let

    fun threads(){
//      println("Hello World")
//      Thread.sleep(5000)
//      println("Hello World")

        println("Hello World")
        println("Hello World")
        println("Hello World")
        thread{
            Thread.sleep(5000)
            println("Inside thread..")
        }
        println("Hello World")
        println("Hello World")

    }



}