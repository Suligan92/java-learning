# TaskApp API

| Ce vrem | Metodă | URL | Status |
|---|---|---|---|
| creează o sarcină | POST | /tasks | 201 |
| lista sarcinilor | GET | /tasks | 200 |
| sortare după titlu | GET | /tasks?sort=title | 200 |
| nefinalizate primele | GET | /tasks?sort=undoneFirst | 200 |
| o sarcină | GET | /tasks/{id} | 200 |
| marchează terminată | PATCH | /tasks/{id} | 200 |
| șterge o sarcină | DELETE | /tasks/{id} | 204 |
| șterge cele terminate | DELETE | /tasks?status=done | 204 |
| sarcini nefinalizate | GET | /tasks?status=undone | 200 |
| căutare după titlu | GET | /tasks?search={text} | 200 |

## PATCH /tasks/{id}: corpul cererii

{ "done": true }

## Eroare 404

{
"status": 404,
"error": "Not Found",
"message": "Task with id 99999 not found"
}