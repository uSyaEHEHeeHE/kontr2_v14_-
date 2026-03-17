abstract class AbstractVehicle : Vihicle {
    abstract val brand: String
    abstract val power: Int
    abstract  val price: Double
    override fun showInfo() {
        println("Автомобиль: $brand, Мощность: $power л.с, Цена: $price")
    }

}