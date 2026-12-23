Feature: Channel_Add with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Channel_Add | RheinCare Public API
    Given Channels_Module channel data
      | API Contact Email | rheincare.public.api@yopmail.com |
      | Access Rule       | Allow access from any IP address |
      | Channel Name      | RheinCare Public API |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Partner Integration API
    Given Channels_Module channel data
      | API Contact Email       | rheincare.partner.integration@yopmail.com |
      | Access Rule             | Allow access from whitelisted IP addresses only |
      | Channel Name            | RheinCare Partner Integration API |
      | Whitelist IP Address 1  | 192.0.2.10 |
      | Whitelist IP Address 10 | 192.0.2.92 |
      | Whitelist IP Address 11 | 198.51.100.103 |
      | Whitelist IP Address 12 | 203.0.113.114 |
      | Whitelist IP Address 2  | 198.51.100.25 |
      | Whitelist IP Address 3  | 203.0.113.15 |
      | Whitelist IP Address 4  | 192.0.2.26 |
      | Whitelist IP Address 5  | 198.51.100.37 |
      | Whitelist IP Address 6  | 203.0.113.48 |
      | Whitelist IP Address 7  | 192.0.2.59 |
      | Whitelist IP Address 8  | 198.51.100.70 |
      | Whitelist IP Address 9  | 203.0.113.81 |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Mobile App API
    Given Channels_Module channel data
      | API Contact Email       | rheincare.mobile.app@yopmail.com |
      | Access Rule             | Allow access from whitelisted IP addresses only |
      | Channel Name            | RheinCare Mobile App API |
      | Whitelist IP Address 1  | 203.0.113.50 |
      | Whitelist IP Address 10 | 203.0.113.59 |
      | Whitelist IP Address 11 | 203.0.113.60 |
      | Whitelist IP Address 12 | 203.0.113.61 |
      | Whitelist IP Address 2  | 203.0.113.51 |
      | Whitelist IP Address 3  | 203.0.113.52 |
      | Whitelist IP Address 4  | 203.0.113.53 |
      | Whitelist IP Address 5  | 203.0.113.54 |
      | Whitelist IP Address 6  | 203.0.113.55 |
      | Whitelist IP Address 7  | 203.0.113.56 |
      | Whitelist IP Address 8  | 203.0.113.57 |
      | Whitelist IP Address 9  | 203.0.113.58 |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Web Portal API
    Given Channels_Module channel data
      | API Contact Email | rheincare.web.portal@yopmail.com |
      | Access Rule       | Allow access from any IP address |
      | Channel Name      | RheinCare Web Portal API |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Telehealth API
    Given Channels_Module channel data
      | API Contact Email       | rheincare.telehealth@yopmail.com |
      | Access Rule             | Allow access from whitelisted IP addresses only |
      | Channel Name            | RheinCare Telehealth API |
      | Whitelist IP Address 1  | 192.0.2.0/28 |
      | Whitelist IP Address 10 | 192.0.2.96/28 |
      | Whitelist IP Address 11 | 198.51.100.96/29 |
      | Whitelist IP Address 12 | 203.0.113.96/28 |
      | Whitelist IP Address 2  | 198.51.100.0/30 |
      | Whitelist IP Address 3  | 203.0.113.0/29 |
      | Whitelist IP Address 4  | 192.0.2.32/28 |
      | Whitelist IP Address 5  | 198.51.100.32/29 |
      | Whitelist IP Address 6  | 203.0.113.32/28 |
      | Whitelist IP Address 7  | 192.0.2.64/29 |
      | Whitelist IP Address 8  | 198.51.100.64/28 |
      | Whitelist IP Address 9  | 203.0.113.64/30 |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Internal Services API
    Given Channels_Module channel data
      | API Contact Email       | rheincare.internal.services@yopmail.com |
      | Access Rule             | Allow access from whitelisted IP addresses only |
      | Channel Name            | RheinCare Internal Services API |
      | Whitelist IP Address 1  | 2001:db8:100::10 |
      | Whitelist IP Address 10 | 2001:db8:100::19 |
      | Whitelist IP Address 11 | 2001:db8:100::20 |
      | Whitelist IP Address 12 | 2001:db8:100::21 |
      | Whitelist IP Address 2  | 2001:db8:100::11 |
      | Whitelist IP Address 3  | 2001:db8:100::12 |
      | Whitelist IP Address 4  | 2001:db8:100::13 |
      | Whitelist IP Address 5  | 2001:db8:100::14 |
      | Whitelist IP Address 6  | 2001:db8:100::15 |
      | Whitelist IP Address 7  | 2001:db8:100::16 |
      | Whitelist IP Address 8  | 2001:db8:100::17 |
      | Whitelist IP Address 9  | 2001:db8:100::18 |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Analytics API
    Given Channels_Module channel data
      | API Contact Email       | rheincare.analytics@yopmail.com |
      | Access Rule             | Allow access from whitelisted IP addresses only |
      | Channel Name            | RheinCare Analytics API |
      | Whitelist IP Address 1  | 2001:db8:200::/64 |
      | Whitelist IP Address 10 | 192.0.2.160/29 |
      | Whitelist IP Address 11 | 198.51.100.160/28 |
      | Whitelist IP Address 12 | 203.0.113.160/29 |
      | Whitelist IP Address 2  | 192.0.2.128/29 |
      | Whitelist IP Address 3  | 198.51.100.128/28 |
      | Whitelist IP Address 4  | 203.0.113.128/29 |
      | Whitelist IP Address 5  | 2001:db8:201::/64 |
      | Whitelist IP Address 6  | 192.0.2.144/28 |
      | Whitelist IP Address 7  | 198.51.100.144/29 |
      | Whitelist IP Address 8  | 203.0.113.144/28 |
      | Whitelist IP Address 9  | 2001:db8:202::/64 |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Doctor Network API
    Given Channels_Module channel data
      | API Contact Email | rheincare.doctor.network@yopmail.com |
      | Access Rule       | Allow access from any IP address |
      | Channel Name      | RheinCare Doctor Network API |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Order Management API
    Given Channels_Module channel data
      | API Contact Email       | rheincare.order.management@yopmail.com |
      | Access Rule             | Allow access from whitelisted IP addresses only |
      | Channel Name            | RheinCare Order Management API |
      | Whitelist IP Address 1  | 198.51.100.80 |
      | Whitelist IP Address 10 | 203.0.113.184 |
      | Whitelist IP Address 11 | 198.51.100.185 |
      | Whitelist IP Address 12 | 2001:db8:300::22 |
      | Whitelist IP Address 2  | 198.51.100.81 |
      | Whitelist IP Address 3  | 198.51.100.82 |
      | Whitelist IP Address 4  | 2001:db8:300::20 |
      | Whitelist IP Address 5  | 192.0.2.180 |
      | Whitelist IP Address 6  | 203.0.113.181 |
      | Whitelist IP Address 7  | 198.51.100.182 |
      | Whitelist IP Address 8  | 2001:db8:300::21 |
      | Whitelist IP Address 9  | 192.0.2.183 |
    When Channel_Add runs

  Scenario: Channel_Add | RheinCare Secure Client API
    Given Channels_Module channel data
      | API Contact Email       | rheincare.secure.client@yopmail.com |
      | Access Rule             | Allow access from whitelisted IP addresses only |
      | Channel Name            | RheinCare Secure Client API |
      | Whitelist IP Address 1  | 192.0.2.200 |
      | Whitelist IP Address 10 | 203.0.113.206 |
      | Whitelist IP Address 11 | 192.0.2.207 |
      | Whitelist IP Address 12 | 2001:db8:402::/64 |
      | Whitelist IP Address 2  | 192.0.2.201 |
      | Whitelist IP Address 3  | 203.0.113.0/29 |
      | Whitelist IP Address 4  | 2001:db8:400::/64 |
      | Whitelist IP Address 5  | 198.51.100.202 |
      | Whitelist IP Address 6  | 203.0.113.203 |
      | Whitelist IP Address 7  | 192.0.2.204 |
      | Whitelist IP Address 8  | 2001:db8:401::/64 |
      | Whitelist IP Address 9  | 198.51.100.205 |
    When Channel_Add runs
