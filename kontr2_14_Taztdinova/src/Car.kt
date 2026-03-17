import kotlinx.coroutines.delay

class Car(
    override val brand: String,
    override val power: Int,
    override val price: Double,
): AbstractVehicle() {
    override fun getTax(): Double {
        return if (power < 100) price * 0.01
        else if (power < 200) price * 0.02
        else price * 0.03
    }

    fun slowInfo() {
        Thread.sleep(2000)
        println("С задержкой")
        showInfo()
        println("Налог: ${getTax()} руб.")
    }

    suspend fun repeatShow(n: Int) {
        delay(1000)
        for (i in 1..n){
            println("Запуск с $i из $n")
            slowInfo()
            println("Налог: ${getTax()} руб.")
            if (i < n) delay(1000)
        }
    }

}