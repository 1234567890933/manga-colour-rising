.class public final Lb/a0/y/s/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/s/h;


# instance fields
.field public final a:Lb/s/f;

.field public final b:Lb/s/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/s/b<",
            "Lb/a0/y/s/g;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lb/s/j;


# direct methods
.method public constructor <init>(Lb/s/f;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    new-instance v0, Lb/a0/y/s/i$a;

    invoke-direct {v0, p0, p1}, Lb/a0/y/s/i$a;-><init>(Lb/a0/y/s/i;Lb/s/f;)V

    iput-object v0, p0, Lb/a0/y/s/i;->b:Lb/s/b;

    new-instance v0, Lb/a0/y/s/i$b;

    invoke-direct {v0, p0, p1}, Lb/a0/y/s/i$b;-><init>(Lb/a0/y/s/i;Lb/s/f;)V

    iput-object v0, p0, Lb/a0/y/s/i;->c:Lb/s/j;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lb/a0/y/s/g;
    .locals 5

    const-string v0, "SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lb/s/h;->d(Ljava/lang/String;I)Lb/s/h;

    move-result-object v0

    if-nez p1, :cond_0

    invoke-virtual {v0, v1}, Lb/s/h;->g(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1, p1}, Lb/s/h;->h(ILjava/lang/String;)V

    :goto_0
    iget-object p1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->b()V

    iget-object p1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Lb/s/l/b;->a(Lb/s/f;Lb/u/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    const-string v1, "work_spec_id"

    invoke-static {p1, v1}, Lb/i/b/e;->r(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v3, "system_id"

    invoke-static {p1, v3}, Lb/i/b/e;->r(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    new-instance v3, Lb/a0/y/s/g;

    invoke-direct {v3, v1, v2}, Lb/a0/y/s/g;-><init>(Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v2, v3

    :cond_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lb/s/h;->i()V

    return-object v2

    :catchall_0
    move-exception v1

    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lb/s/h;->i()V

    throw v1
.end method

.method public b(Lb/a0/y/s/g;)V
    .locals 1

    iget-object v0, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->b()V

    iget-object v0, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->c()V

    :try_start_0
    iget-object v0, p0, Lb/a0/y/s/i;->b:Lb/s/b;

    invoke-virtual {v0, p1}, Lb/s/b;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->g()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->g()V

    throw p1
.end method

.method public c(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->b()V

    iget-object v0, p0, Lb/a0/y/s/i;->c:Lb/s/j;

    invoke-virtual {v0}, Lb/s/j;->a()Lb/u/a/f/f;

    move-result-object v0

    const/4 v1, 0x1

    if-nez p1, :cond_0

    .line 1
    iget-object p1, v0, Lb/u/a/f/e;->b:Landroid/database/sqlite/SQLiteProgram;

    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteProgram;->bindNull(I)V

    goto :goto_0

    .line 2
    :cond_0
    iget-object v2, v0, Lb/u/a/f/e;->b:Landroid/database/sqlite/SQLiteProgram;

    invoke-virtual {v2, v1, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 3
    :goto_0
    iget-object p1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->c()V

    :try_start_0
    invoke-virtual {v0}, Lb/u/a/f/f;->a()I

    iget-object p1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->g()V

    iget-object p1, p0, Lb/a0/y/s/i;->c:Lb/s/j;

    .line 4
    iget-object v1, p1, Lb/s/j;->c:Lb/u/a/f/f;

    if-ne v0, v1, :cond_1

    iget-object p1, p1, Lb/s/j;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_1
    return-void

    :catchall_0
    move-exception p1

    .line 5
    iget-object v1, p0, Lb/a0/y/s/i;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->g()V

    iget-object v1, p0, Lb/a0/y/s/i;->c:Lb/s/j;

    invoke-virtual {v1, v0}, Lb/s/j;->c(Lb/u/a/f/f;)V

    throw p1
.end method
