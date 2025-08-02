// 삭제 기능
const deleteButton = document.getElementById('delete-btn');

if (deleteButton) {
    deleteButton.addEventListener('click', event => {
        const id = document.getElementById('article-id').value;

        function success() {
            alert('글의 삭제가 완료되었습니다.');
            location.replace('/articles');
        }

        function fail() {
            alert('글을 삭제할 권한이 없습니다.');
            location.replace('/articles');
        }

        httpRequest('DELETE', `/api/articles/${id}`, null, success, fail);
    });
}

// 수정 기능
const modifyButton = document.getElementById('modify-btn');

if (modifyButton) {
    modifyButton.addEventListener('click', event => {
        const params = new URLSearchParams(location.search);
        const id = params.get('id');

        const formData = new FormData();
        formData.append("title", document.getElementById('title').value);
        formData.append("content", document.getElementById('content').value);

        const imageInput = document.getElementById('imageFiles');
        if (imageInput && imageInput.files.length > 0) {
            for (let file of imageInput.files) {
                formData.append("imageFiles", file);
            }
        }

        fetch(`/api/articles/${id}`, {
            method: 'PUT',
            headers: {
                Authorization: 'Bearer ' + localStorage.getItem('access_token')
            },
            body: formData
        }).then(response => {
            if (response.ok) {
                alert('글이 수정 완료되었습니다.');
                location.replace(`/articles/${id}`);
            } else {
                alert('글을 수정할 권한이 없습니다.');
                location.replace(`/articles/${id}`);
            }
        });
    });
}

// 생성 기능
const createForm = document.getElementById('create-form');

if (createForm) {
    createForm.addEventListener('submit', event => {
        event.preventDefault();

        const formData = new FormData(createForm);

        fetch('/api/articles', {
            method: 'POST',
            headers: {
                Authorization: 'Bearer ' + localStorage.getItem('access_token')
            },
            body: formData
        }).then(response => {
            if (response.ok) {
                alert('글 등록이 완료되었습니다.');
                location.replace('/articles');
            } else {
                alert('글 등록에 실패했습니다.');
                location.replace('/articles');
            }
        });
    });
}
