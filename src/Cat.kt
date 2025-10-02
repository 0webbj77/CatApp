class Cat (val name: String, var age: Int, var weight: Int) {

    public fun walk() : Boolean
    {
        if(weight > 5) {
            weight--
            return true
        }
        return false
    }

    public fun eat(amount: Int) : Boolean
    {
        if ((weight + amount) <= 20) {
            weight + amount
            return true
        }
        return false
    }

    override fun toString() : String {
        return "Name: $name Age: $age"
    }
}
