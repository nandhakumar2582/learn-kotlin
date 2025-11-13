class PhraseFive {
    fun collections(){
        // List
        val names: List<String> = listOf("Name 1", "Name 2", "Name 3")
        println(names[0])

        val namesMutable: MutableList<String> = mutableListOf("Name 1", "Name 2", "Name 3")
        namesMutable.add("Name 4")
        namesMutable.remove("Name 1")
        println(names[0])
        namesMutable.forEach { println(it) }

        //Set
        val namesSet = setOf<String>("Name 1", "Name 2", "Name 3","Name 1")
        println(namesSet)

        //Map
        val users = mapOf<Int, String>(1 to "Naruto", 2 to "Spiderman", 3 to "Batman")
        print(users[1])

        val usersMutableMap = mutableMapOf<Int, String>(1 to "Naruto", 2 to "Spiderman", 3 to "Batman")
        print(users[1])
        usersMutableMap[1] = "Sasuke"
        usersMutableMap.remove(2)
        usersMutableMap.forEach { println(it) }
        usersMutableMap.forEach { (key, value) -> println("$key -- $value") }

        //flatten
        val listAndSet: List<Set<Int>> = listOf(setOf(1,2,3), setOf(3,4,5), setOf(6,7))
        val flattenListAndSet = listAndSet.flatten()
        flattenListAndSet.forEach { println(it) }

        //list methods with string
        println(flattenListAndSet.joinToString())
        println(flattenListAndSet.joinToString(separator = " | ", prefix = "Start : ", postfix = " : End "))
        val sampleStringBuffer = StringBuffer("Numbers ")
        println(flattenListAndSet.joinTo(sampleStringBuffer))

        val numbersInRange = 1..15.toLong()

        println(numbersInRange.joinToString(limit = 10))
        println(numbersInRange.joinToString(limit = 10, truncated = "<<>>>>"))

        println(numbersInRange.joinToString { "Number: $it count" })


        //filtering
        val list1 = arrayOf("one","two","three","four")
        list1.filter { it.length < 4 }.forEach { print(it) }
        println()
        list1.filterIndexed { index, s -> index % 2 == 0 }.forEach { print(it) }
        println()
        list1.filterNot { it.length < 4 }.forEach { print(it) }
        println()
        val list2 = arrayOf("one","two","three","four",1,2)
        list2.filterIsInstance<Int>().forEach { print(it) }
        println()
        val (match, rest) = list1.partition { it.length < 4 }
        println(match)
        println(rest)

        println(list1.any{it.length==3})
        println(list1.none({it.length==4}))
        println(list1.all({it.length==3}))

        val list3 = mutableListOf("one","two","three","four")
       val plusList = list3 + "Five"
        println(plusList)
       val minusList = list3 - mutableListOf("one","two")
        println(minusList)

        //group
        val numbers = listOf("one", "two","three","four")
        println(numbers.groupBy { it.first().uppercase() })
        println(numbers.groupBy(keySelector = {it.first()}, valueTransform = {it.uppercase()}))

        println(numbers.slice(0..3))
        println(numbers.slice(0..3 step 2))
        println(numbers.slice(setOf(3,2,0)))

        //take, takeLast, drop,dropLast, takeWhile,takeLastWhile,dropWhile, dropLastWhile

        //chunked
        val num = (1..13).toList()
        println(num.chunked(3))
        println(num.chunked(3){it.sum()})
        println(num.chunked(3, {it.sum()}))
        println(num.chunked(3, transform = {it.sum()}))
        println(num.chunked(3))
        println(num.windowed(3))
        println(num.windowed(3, step = 2))


        //first(has transform for filtering), last(has transform for filtering), random, isEmpty
        //aggregate functions -- sum,maxOrNull,minOrNull,average,count, sumOf(uses transform)
        //sorted, sortedWith(using comparator), sortWith(compareBy{it.price}), sortWith(compareBy{it.price}.thenBy{it.price})
    }
}