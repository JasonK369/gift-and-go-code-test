# Gift and Go Technical Assessment

## How to use the endpoint
There is only one endpoint exposed: POST /file/process

The default port is 8080, so if you run locally, you can call the endpoint like: localhost:8080/file/process

The requirement said I have to create an output file.
However, there is no requirement saying that where should I put the endpoint

So I've returned the json file in the endpoint:
you can use this curl command to save the json file
`curl --location 'localhost:8080/file/process' --form 'file=@"/Users/jasonkwong/side-project/giftandgo_code_test/input.txt"' -O --remote-header-name`
