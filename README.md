# E-commerce App

Here's the source code for the mobile e-commerce application I've been working on.

## Business Requirements
The main goal of this app is to give users a simple way to shop online. Users need to be able to browse a product catalog, tap on items to see more details and pricing, and add them to a shopping cart. From the cart, they can review their items and go through a checkout flow to complete their purchase. 

## Architecture Overview
I decided to go with MVVM (Model-View-ViewModel) and a Clean Architecture approach. I kept the UI logic in Jetpack Compose, managed state using ViewModels, and separated the core business logic into domain use cases. For fetching data, I used Retrofit/Ktor to hit the APIs and set up some simple local caching. Everything is tied together with dependency injection to make it easier to test later.

## How to Build and Run

**For Android:**
1. Make sure you have Android Studio installed.
2. Open Android Studio, click `File > Open`, and select this project folder.
3. Let Gradle sync and download all the dependencies.
4. Plug in your Android phone (or start an emulator) and hit the Run button to install it.

**For iOS:**
(If we set this up for multiplatform later)
1. You'll need a Mac with Xcode.
2. Go into the `iosApp` directory from your terminal and run `pod install`.
3. Open the `.xcworkspace` file in Xcode.
4. Pick a simulator and press Cmd+R to run.

## Trade-offs and Assumptions
To get this up and running quickly, I used some dummy API data (DummyJSON) instead of waiting for a real backend to be built. I also kept the cart storage pretty simple for now using local cache instead of setting up a full Room database. 

I assumed we're targeting modern devices, so the minimum requirements are Android 8.0 and iOS 14.0. Using Clean Architecture definitely added a bit more boilerplate code than a simple app might need, but I figured it's a good trade-off so the project stays maintainable if it grows.