Feature: User Account Creation API


  Scenario: Get all posts
When user sends GET request to get all posts
Then response status code should be 200

Scenario: Get single post
When user sends GET request for post with id 1
Then response status code should be 200
And response should contain post id 1

Scenario: Create a post
When user sends POST request to create a post
Then response status code should be 201
And response should contain title "foo"

Scenario: Update a post using PUT
When user sends PUT request to update post with id 1
Then response status code should be 200
And response should contain title "foo"

Scenario: Patch a post
When user sends PATCH request to update title of post with id 1
Then response status code should be 200
And response should contain title "Prime"

Scenario: Delete a post
When user sends DELETE request for post with id 1
Then response status code should be 200