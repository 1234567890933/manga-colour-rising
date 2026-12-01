.class public abstract Lb/s/b;
.super Lb/s/j;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lb/s/j;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lb/s/f;)V
    .locals 0

    invoke-direct {p0, p1}, Lb/s/j;-><init>(Lb/s/f;)V

    return-void
.end method


# virtual methods
.method public abstract d(Lb/u/a/f/f;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/u/a/f/f;",
            "TT;)V"
        }
    .end annotation
.end method

.method public final e(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    invoke-virtual {p0}, Lb/s/j;->a()Lb/u/a/f/f;

    move-result-object v0

    :try_start_0
    invoke-virtual {p0, v0, p1}, Lb/s/b;->d(Lb/u/a/f/f;Ljava/lang/Object;)V

    .line 1
    iget-object p1, v0, Lb/u/a/f/f;->c:Landroid/database/sqlite/SQLiteStatement;

    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    iget-object p1, p0, Lb/s/j;->c:Lb/u/a/f/f;

    if-ne v0, p1, :cond_0

    iget-object p1, p0, Lb/s/j;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_0
    return-void

    :catchall_0
    move-exception p1

    .line 3
    invoke-virtual {p0, v0}, Lb/s/j;->c(Lb/u/a/f/f;)V

    throw p1
.end method
