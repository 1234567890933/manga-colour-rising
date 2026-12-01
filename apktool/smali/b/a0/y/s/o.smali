.class public final Lb/a0/y/s/o;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/s/n;


# instance fields
.field public final a:Lb/s/f;

.field public final b:Lb/s/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/s/b<",
            "Lb/a0/y/s/m;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lb/s/j;

.field public final d:Lb/s/j;


# direct methods
.method public constructor <init>(Lb/s/f;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    new-instance v0, Lb/a0/y/s/o$a;

    invoke-direct {v0, p0, p1}, Lb/a0/y/s/o$a;-><init>(Lb/a0/y/s/o;Lb/s/f;)V

    iput-object v0, p0, Lb/a0/y/s/o;->b:Lb/s/b;

    new-instance v0, Lb/a0/y/s/o$b;

    invoke-direct {v0, p0, p1}, Lb/a0/y/s/o$b;-><init>(Lb/a0/y/s/o;Lb/s/f;)V

    iput-object v0, p0, Lb/a0/y/s/o;->c:Lb/s/j;

    new-instance v0, Lb/a0/y/s/o$c;

    invoke-direct {v0, p0, p1}, Lb/a0/y/s/o$c;-><init>(Lb/a0/y/s/o;Lb/s/f;)V

    iput-object v0, p0, Lb/a0/y/s/o;->d:Lb/s/j;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 3

    iget-object v0, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->b()V

    iget-object v0, p0, Lb/a0/y/s/o;->c:Lb/s/j;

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
    iget-object p1, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->c()V

    :try_start_0
    invoke-virtual {v0}, Lb/u/a/f/f;->a()I

    iget-object p1, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->g()V

    iget-object p1, p0, Lb/a0/y/s/o;->c:Lb/s/j;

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
    iget-object v1, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->g()V

    iget-object v1, p0, Lb/a0/y/s/o;->c:Lb/s/j;

    invoke-virtual {v1, v0}, Lb/s/j;->c(Lb/u/a/f/f;)V

    throw p1
.end method

.method public b()V
    .locals 3

    iget-object v0, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->b()V

    iget-object v0, p0, Lb/a0/y/s/o;->d:Lb/s/j;

    invoke-virtual {v0}, Lb/s/j;->a()Lb/u/a/f/f;

    move-result-object v0

    iget-object v1, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->c()V

    :try_start_0
    invoke-virtual {v0}, Lb/u/a/f/f;->a()I

    iget-object v1, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->g()V

    iget-object v1, p0, Lb/a0/y/s/o;->d:Lb/s/j;

    .line 1
    iget-object v2, v1, Lb/s/j;->c:Lb/u/a/f/f;

    if-ne v0, v2, :cond_0

    iget-object v0, v1, Lb/s/j;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_0
    return-void

    :catchall_0
    move-exception v1

    .line 2
    iget-object v2, p0, Lb/a0/y/s/o;->a:Lb/s/f;

    invoke-virtual {v2}, Lb/s/f;->g()V

    iget-object v2, p0, Lb/a0/y/s/o;->d:Lb/s/j;

    invoke-virtual {v2, v0}, Lb/s/j;->c(Lb/u/a/f/f;)V

    throw v1
.end method
