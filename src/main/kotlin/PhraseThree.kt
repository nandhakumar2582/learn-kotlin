class Car{
    var name = ""
    var model = ""
    var color = ""
    var door = 0

    fun move(){
        println("The car is moving...")
    }

    fun stop(){
        println("The car has stopped")
    }
}

class NewCar(var name: String, model:String, color:String, doors:Int){
    var model:String = model
    var color:String = color
    var doors:Int = doors

}


//getter and setter
class User(name:String,var lastName:String, var age: Int){
    var name:String
        get(){
            return name
        }
        set(value){
            name = value
        }
    init {
        println("Init called")
        if(name.lowercase().startsWith("a")){
            this.name = name
        } else{
            this.name = "default"
        }
    }

    constructor(name: String):this(name,"default",0){
        println("constructor 1 called")
    }

    constructor(name: String, lastName: String):this(name,lastName,0){
        println("constructor 2 called")
    }
}


//lateinit
class Admin{
    lateinit var name: String
    init {
        println("Init called in Admin")
    }
}


//static
class Calculator{
    companion object{
        fun sum(a:Int, b:Int) = a+b
    }
}

//singleton
class Database private constructor(){
    companion object{
        private var instance: Database? = null

        fun getInstance(): Database?{
            if(instance == null){
                instance = Database()
            }

            return instance
        }
    }
}

object Database1{
    init {

    }
}

