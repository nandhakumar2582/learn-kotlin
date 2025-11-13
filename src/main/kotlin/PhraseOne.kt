class PhraseOne {
    fun variables() {
        var userName: String = "Batman"
        userName = "Spiderman"
        println("Hello $userName")

        val age: Int = 3
        println("Age $age")
    }

    fun dataTypes() {
        val name: String = "Batman"
        val ageOfBatman: Int = 3

        val integerMaxValue = Int.MAX_VALUE
        val integerMinValue = Int.MIN_VALUE
        println("integerMaxValue $integerMaxValue")
        println("integerMinValue $integerMinValue")

        val byteMaxValue = Byte.MAX_VALUE
        val byteMinValue = Byte.MIN_VALUE
        println("byteMaxValue $byteMaxValue")
        println("byteMinValue $byteMinValue")

        val shortMaxValue = Short.MAX_VALUE
        val shortMinValue = Short.MIN_VALUE
        println("shortMaxValue $shortMaxValue")
        println("shortMinValue $shortMinValue")

        val longMaxValue = Long.MAX_VALUE
        val longMinValue = Long.MIN_VALUE
        println("longMaxValue $longMaxValue")
        println("longMinValue $longMinValue")

        val myNumber = 20L
        println("myNumber $myNumber")

        val myFloatNumber: Float = 2.5f
        println("myFloatNumber $myFloatNumber")

        val myDoubleNumber: Double = 2.5
        println("myDoubleNumber $myDoubleNumber")

        val myIntDoubleNumber: Double = 2.0
        println("myIntDoubleNumber $myIntDoubleNumber")

        val myCharValue: Char = 'a'
        println("myCharValue $myCharValue")

        val myBoolValue: Boolean = true
        println("myBoolValue $myBoolValue")
    }

    fun operators() {
        val x = 5
        val y = 3
        println("x+y ${x + y}")
        println("x-y ${x - y}")
        println("x*y ${x * y}")
        println("x/y ${x / y}")
        println("x%y ${x % y}")

        var result = 20
        result += 10
        println("result+=10 $result")
        result -= 10
        println("result-=10 $result")
        result *= 10
        println("result*=10 $result")
        result /= 10
        println("result/10 $result")
        result %= 10
        println("result%10 $result")

        println("result++ ${result++}")
        println("result-- ${result--}")
        println("++result ${++result}")
        println("--result ${--result}")

        println(x == y)
        println(x != y)
    }

    fun controlFlow() {
        val isActive = true
        if (isActive) {
            println("Active")
        } else {
            println("Not Active")
        }

        val a = 30;
        if (a == 30) {
            println("value is 30")
        } else if (a == 2) {
            println("value is 2")
        } else {
            println("value is $a")
        }
    }

    fun comparisonAndLogicalOperators() {
        val a = 1
        val b = 2
        val isActive = true
        var result = a == b
        result = a != b
        result = a <= b
        result = a >= b
        result = a > b
        result = a < b
        result = isActive && a == b
        result = !isActive || a == b
        result = !(a == b)

        val text = if (a == b) "YES" else "NO"


    }
}