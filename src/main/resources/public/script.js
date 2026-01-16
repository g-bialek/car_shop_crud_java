
document.getElementById("sendBtn").onclick = async () => {
    console.log("TEST")
    let json = await fetchPostAsync()
    console.log(json)

    alert(JSON.stringify(json[0]))
}

fetchPostAsync = async () => {

    const data = JSON.stringify({
           model:document.getElementById("carModel").value,
           rok:document.getElementById("selectYear").value,
           airbags:[
               {"discription":"kierowca","value":document.getElementById("airbagOne").checked},
               {"discription":"pasażer","value":document.getElementById("airbagTwo").checked},
               {"discription":"kanapa","value":document.getElementById("airbagThree").checked},
               {"discription":"boczne","value":document.getElementById("airbagFour").checked}],
           kolor: document.getElementById("carColor").value
    })
    
    console.log(data)

    const options = {
             method: "POST",
             body: data,
    };
 
    let response = await fetch("/add", options)
 
    if (!response.ok){
        console.log(response)
        return response.status

    }
    else{
        console.log(response)
        return await response.json() // response.json

    }

 }