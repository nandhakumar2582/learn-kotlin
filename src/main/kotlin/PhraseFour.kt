//enum

enum class Direction(var direction:String, var distance:Int){
    NORTH("north",1),
    SOUTH("south",2),
    EAST("east",3),
    WEST("west",4);

    fun printData(){
        println("Direction $direction and Distance: $distance")
    }
}

//inner class

class ListView(val items: Array<String>){
    inner class ListViewItems(){
        fun displayITem(position:Int){
            println(items[position])
        }
    }
}

//inheritance
open class Vehicle(val name: String, val color: String){
   open fun move(){
        println("$name is moving")
    }

    fun stop(){
        println("$name has stopped")
    }
}

class ModernCar(name: String, color: String, var engines: Int, val doors: Int):Vehicle(name,color){}

class Plane(name: String,color: String, val engines:Int, val doors:Int): Vehicle(name,color){
    override fun move(){
        flying()
        super.move()
    }

    fun flying(){
        println("The plane is flying")
    }
}

//sealed class
sealed class Result(val message:String){
    fun showMessage() =println("The result is $message")
    class Success(message:String):Result(message)
    class Error(message:String):Result(message)
    sealed class Data(message:String):Result(message){
        class MapData(data: String,message:String):Data(message)
        class StringData(data: String,message:String):Data(message)
    }
}

//abstract class

abstract class ModernVehicle{
    abstract fun move()
    fun stop(){}
}

class ModernBike :ModernVehicle(){
    override fun move() {
        TODO("Not yet implemented")
    }
}

//data class(automatically implements hoashcode, tostring, equals)
data class NewUser(var firstName: String, var lastName: String){
    var age: Int = 0
}

//interface

interface Engine{
    fun startEngine()
}

class modernEngineCar(val name:String, val color:String):Engine{
    override fun startEngine() {

    }

}

//delegation

interface A{
    fun print()
}

interface B{
    fun print1()
}

class ChildA:A{
    override fun print() {

    }
}

class ChildB:B{
    override fun print1() {

    }
}

class ChildBAndC : A by ChildA(), B by ChildB(){
    override fun print1() {}
    override fun print() {}
}


