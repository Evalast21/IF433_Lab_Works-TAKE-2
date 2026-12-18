package oop_001_ataraxiaaria.week01.oop_00000148140_ataraxiaaria.week08.Guided2

class City(val name: String)
class Address(val city: City?)
class DeliveryDetails(val address: Address?)
class Order(val deliveryDetails: DeliveryDetails?, val totalPrice: Int?)