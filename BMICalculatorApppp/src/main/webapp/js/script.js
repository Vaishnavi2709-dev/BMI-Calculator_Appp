function validateForm()
{
    let name =
        document.getElementById("name").value;

    let weight =
        document.getElementById("weight").value;

    let height =
        document.getElementById("height").value;

    if(name == "" || weight == "" || height == "")
    {
        alert("All fields are required");
        return false;
    }

    if(weight <= 0 || height <= 0)
    {
        alert("Enter valid values");
        return false;
    }

    return true;
}