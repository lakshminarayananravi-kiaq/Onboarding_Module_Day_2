@fleet
Feature: RouteIQ Onboarding - Fleet & vehhicles

Background:
Given user is logged in and on the Operations dashboard
When user clicks on Onboarding from the sidebar menu
Then onboarding page should be displayed
When user fills organization details

 | Organization name       | RouteIQ Demo Organization                              |
 | Primary branch name     | Bhiwandi central hub                                   |
 | Hub Code                | BH-001                                                 |
 |Depot Address            | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                    | Chennai                                                |
 | State                   | Tamil Nadu                                             |
 | Postal Code             | 600119                                                 |
 | Operating timezone      | Asia/Kolkata                                           |
 | Operating hours         | 09:00 - 20:00                                          |
 
 And user clicks on Continue button
 Then setup progress should show "2 / 4"
 

@positive @addvehicle
Scenario: Add a new vehicle in the list
When click the Add vehicle button
And user fills vehicle details
| Registration Plate      | FAKER_REGNO |
| Fuel type               | Diesel      |
| Model                   | Tata Ace    |
| PayLoad Capacity        | 2.5         |
| Body Type               | Dry Van     |
| Telematics Feed         | ACTIVE GPS  |

And user clicks on Save Vehicle button
Then new vehicle should be shown in the list


