fun main(){
    val phraseOne = PhraseOne()

    //Variables
    //phraseOne.variables()

    //Data Types
    //phraseOne.dataTypes()

    //Operators
    //phraseOne.operators()

    //Control Flow
    //phraseOne.controlFlow()

    //Comparison and Logical Operators
    //phraseOne.comparisonAndLogicalOperators()

    val phraseTwo = PhraseTwo()

    //Nullability
    //phraseTwo.nullability()

    //functions
    //phraseTwo.addAll(1,2,3,4)
    //phraseTwo.add(b = 10, a = 30)

    //loops
    //phraseTwo.loops()

    //arrays
    //phraseTwo.arrays()

    //oops
//    val car1 = Car()
//    car1.name = "Tesla"
//    car1.color = "Red"
//    print(car1.name)
//    car1.move()
//    car1.stop()
//
//    val newCar = NewCar("Tesla", "Mustang","Blue", 2)
//    print(newCar.name)

//    val user = User("bc","xyz",3)
//    println(user.name)
//
//    val user1 = User("bc")
//    val user2 = User("bc","xyz")
//    val user3 = User(name = "test", age = 25, lastName = "test2")

//    val admin = Admin()
//    admin.name = "Unknown"
//    println(admin.name)

    //print(Calculator.sum(2,4))

//    val instance = Database.getInstance()
//
//    val admin1 by lazy {
//        Admin()
//    }
//    admin1.name = "Admin1"


    //ENUM
    //println(Direction.EAST)
//    for(direction in Direction.values()){
//        println(direction)
//    }
//    println(Direction.NORTH.direction)
//    println(Direction.EAST.distance)
//    println(Direction.EAST.name)

    //inner class
    //val listView = ListView(arrayOf("Name 1","Name 2","Name 3","Name 4"))
    //listView.ListViewItems().displayITem(2)

    //inheritance
    //val plane = Plane("plane","red",3,5)
    //plane.move()


    //sealed class
//    fun getData(result:Result){
//        when(result){
//            is Result.Error ->result.showMessage()
//            is Result.Success ->result.showMessage()
//            is Result.Data.MapData ->result.showMessage()
//            is Result.Data.StringData ->result.showMessage()
//        }
//    }
//    val success = Result.Success("success")
//    val error = Result.Error("error")
//    getData(success)

// data class

//val newUser = NewUser("abc","efc")
//println(newUser)




    val phraseFive = PhraseFive()
    //Collections
  //  phraseFive.collections()

    val phraseSix = PhraseSix()

    //lambda
  //  print(phraseSix.add(1,2,{a:Int,b:Int->a+b}))

    //threads
    phraseSix.threads()
}

