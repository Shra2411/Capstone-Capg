Feature: OpenCart Login

Scenario: Login with user standard_user
  Given user is on login page
  When user enters username "standard_user" and password "secret_sauce"
  And clicks on login button
  Then login result should be "Success"

Scenario: Login with user locked_out_user
  Given user is on login page
  When user enters username "locked_out_user" and password "secret_sauce"
  And clicks on login button
  Then login result should be "fail"

Scenario: Login with user problem_user
  Given user is on login page
  When user enters username "problem_user" and password "secret_sauce"
  And clicks on login button
  Then login result should be "Success"

Scenario: Login with user performance_glitch_user
  Given user is on login page
  When user enters username "performance_glitch_user" and password "secret_sauce"
  And clicks on login button
  Then login result should be "Success"

Scenario: Login with user error_user
  Given user is on login page
  When user enters username "error_user" and password "secret_sauce"
  And clicks on login button
  Then login result should be "Success"

Scenario: Login with user visual_user
  Given user is on login page
  When user enters username "visual_user" and password "secret_sauce"
  And clicks on login button
  Then login result should be "Success"

