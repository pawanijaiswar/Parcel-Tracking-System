# Parcel Tracking System

## Project Overview
The **Parcel Tracking System** is a console-based Java application developed using Object-Oriented Programming (OOP) concepts. It simulates a basic courier management system that allows users to book parcels, track deliveries, update parcel statuses, view parcel records, and cancel bookings.

## Features
- **Book a Parcel:** Enter sender and receiver details, parcel weight, and delivery type.
- **Automatic Tracking ID:** Generate a unique tracking ID for every parcel.
- **Track Parcel:** Check the current delivery status using the tracking ID.
- **Update Delivery Status:** Move parcels through different delivery stages.
- **View All Parcels:** Display a summary of all booked parcels.
- **Cancel Parcel:** Cancel a parcel that has not yet been delivered.
- **Delivery Charge Calculation:** Calculate charges based on parcel weight and delivery type.
- **Input Validation:** Handle invalid inputs and prevent incorrect entries.

## Delivery Status
A parcel follows these stages:

1. Booked
2. Picked Up
3. In Transit
4. Out for Delivery
5. Delivered

A parcel can also be marked as **Cancelled**.

## Delivery Types and Charges

| Delivery Type | Charge |
|---|---|
| Standard | ₹30 per kg (minimum ₹50) |
| Express | ₹50 per kg (minimum ₹100) |

## Technologies Used
- Java
- Object-Oriented Programming
- ArrayList
- Java Collections
- Exception Handling
- Scanner Class

## OOP Concepts Implemented
- **Encapsulation:** Private data members and getter methods in the Parcel class.
- **Inheritance:** Sender and Receiver classes inherit from the Person class.
- **Abstraction:** DeliveryService is an abstract class.
- **Polymorphism:** StandardDelivery and ExpressDelivery provide different implementations of delivery charge calculation.


   ```

2. Open the project folder
