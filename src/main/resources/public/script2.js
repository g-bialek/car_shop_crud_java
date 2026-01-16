window.onload = function (){
    getFn()
}

var uuidNow = ""

getFn = async() =>{
    console.log("TEST")
    let json = await fetchPostAsync()
    console.log(json)
    document.getElementById("mainTable").innerHTML = ""
    for(let i=0;i<json.length;i++){
        var newCell = `<div class="tableCell">`
        newCell += `<div>${json[i].id}</div>`
        newCell += `<div>${json[i].uuid}</div>`
        newCell += `<div>${json[i].model}</div>`
        newCell += `<div>${json[i].rok}</div>`
        newCell += `<div class="airbagsCell">`
        for(let x=0;x<json[i].airbags.length;x++){
            newCell +=  `<label>${JSON.stringify(json[i].airbags[x].discription)}:${JSON.stringify(json[i].airbags[x].value)}</label>`
        }    
        newCell += `</div>`
        newCell += `<div style="background-color:${json[i].kolor}; width:50px; height:50px; border-radius: 10px "></div>`
        
        newCell += `<button class="listWorkBtns" id="delBtn${i}">Delete car</button>`
        
        newCell += `<button class="listWorkBtns"  id="editBtn${i}">Edit car</button>`

        newCell += `<a href="uploader.html?uuid=${json[i].uuid}">uploader</a>`
        newCell += `<a href="gallery.html?uuid=${json[i].uuid}">gallery</a>`
        newCell += '</div>'
        document.getElementById("mainTable").innerHTML += newCell
    }

    for(let i=0;i<json.length;i++){
        const btn = document.getElementById("delBtn"+i)

        btn.addEventListener('click', function(){
            console.log(json[i].uuid)

            fetchDel = async() =>{
                const options = {
                    method: "POST",
                    body: JSON.stringify({uuid: json[i].uuid}),
                };
                
                let response = await fetch("/delete", options)

                if (!response.ok){
                    // console.log(response)
                    await getFn()
                    //return response.status
             
                 }
                 else{
                    // console.log(response)
                    await getFn()
                    //return await response.json() // response.json
             
                 }
            }

            fetchDel()
            
        })
    }

    for(let i=0;i<json.length;i++){
        const btn = document.getElementById("editBtn"+i)

        btn.addEventListener('click', function(){
            
            document.getElementById("editFields").style.display = "block"
            document.getElementById("editBG").style.display = "block"
            console.log(json[i].uuid)
            console.log(json[i].model)
            console.log(json[i].rok)

            uuidNow = json[i].uuid

            document.getElementById("yearEdit").innerHTML = ""

            document.getElementById("modelEdit").value = json[i].model

            for(let x=2000;x<=2003;x++){
                if(String(x) == json[i].rok){
                    document.getElementById("yearEdit").innerHTML += `<option selected>${x}</option>`
                }else{
                    document.getElementById("yearEdit").innerHTML += `<option>${x}</option>`
                }
            }
        })
    }

    document.getElementById("editUse").addEventListener("click", function (){
        console.log("CLICK")
            fetchEdit = async() =>{

                console.log(document.getElementById("modelEdit").value)
                console.log(document.getElementById("yearEdit").value)
                let model = document.getElementById("modelEdit").value
                let rok = document.getElementById("yearEdit").value
                console.log(uuidNow)

                const options = {
                    method: "POST",
                    body: JSON.stringify({uuid: uuidNow, model: model, rok: rok}),
                };
                
                let response = await fetch("/update", options)

                if (!response.ok){
                    // console.log(response)
                    await getFn()
                    //return response.status
             
                 }
                 else{
                    // console.log(response)
                    await getFn()
                    //return await response.json() // response.json
             
                 }
            }

            fetchEdit()
            document.getElementById("editFields").style.display = "none"
            document.getElementById("editBG").style.display = "none"
    })

    document.getElementById("editCancel").addEventListener("click", function(){
        document.getElementById("editFields").style.display = "none"
        document.getElementById("editBG").style.display = "none"
    })
    
}






fetchPostAsync = async () => {

    // const data = JSON.stringify({
    //        model:document.getElementById("carModel").value,
    //        rok:document.getElementById("selectYear").value,
    //        airbags:[
    //            {"discription":"kierowca","value":document.getElementById("airbagOne").checked},
    //            {"discription":"pasażer","value":document.getElementById("airbagTwo").checked},
    //            {"discription":"kanapa","value":document.getElementById("airbagThree").checked},
    //            {"discription":"boczne","value":document.getElementById("airbagFour").checked}],
    //        kolor: document.getElementById("carColor").value
    // })
    
    //console.log(data)

    const options = {
             method: "POST",
             body: {},
    };
 
    let response = await fetch("/getCars", options)
 
    if (!response.ok){
       // console.log(response)
        return response.status

    }
    else{
       // console.log(response)
        return await response.json() // response.json

    }

 }

 