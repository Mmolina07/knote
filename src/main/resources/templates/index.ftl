<!DOCTYPE html>
<html>
<head>
    <title>KNote App</title>
</head>
<body>
    <h2>Notes</h2>

    <form method="post" enctype="multipart/form-data" action="/note">
        <textarea name="description" rows="3" cols="40" placeholder="Write your note..."></textarea><br>
        <input type="submit" name="publish" value="Publish">
    </form>

    <hr>

    <#list notes as note>
        <p>${note.description}</p>
        <hr>
    </#list>

</body>
</html>