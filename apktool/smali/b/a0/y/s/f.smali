.class public final Lb/a0/y/s/f;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/s/e;


# instance fields
.field public final a:Lb/s/f;

.field public final b:Lb/s/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/s/b<",
            "Lb/a0/y/s/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb/s/f;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/s/f;->a:Lb/s/f;

    new-instance v0, Lb/a0/y/s/f$a;

    invoke-direct {v0, p0, p1}, Lb/a0/y/s/f$a;-><init>(Lb/a0/y/s/f;Lb/s/f;)V

    iput-object v0, p0, Lb/a0/y/s/f;->b:Lb/s/b;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/Long;
    .locals 4

    const-string v0, "SELECT long_value FROM Preference where `key`=?"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lb/s/h;->d(Ljava/lang/String;I)Lb/s/h;

    move-result-object v0

    if-nez p1, :cond_0

    invoke-virtual {v0, v1}, Lb/s/h;->g(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1, p1}, Lb/s/h;->h(ILjava/lang/String;)V

    :goto_0
    iget-object p1, p0, Lb/a0/y/s/f;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->b()V

    iget-object p1, p0, Lb/a0/y/s/f;->a:Lb/s/f;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Lb/s/l/b;->a(Lb/s/f;Lb/u/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {p1, v1}, Landroid/database/Cursor;->isNull(I)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lb/s/h;->i()V

    return-object v2

    :catchall_0
    move-exception v1

    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lb/s/h;->i()V

    throw v1
.end method

.method public b(Lb/a0/y/s/d;)V
    .locals 1

    iget-object v0, p0, Lb/a0/y/s/f;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->b()V

    iget-object v0, p0, Lb/a0/y/s/f;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->c()V

    :try_start_0
    iget-object v0, p0, Lb/a0/y/s/f;->b:Lb/s/b;

    invoke-virtual {v0, p1}, Lb/s/b;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lb/a0/y/s/f;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->k()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lb/a0/y/s/f;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->g()V

    return-void

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lb/a0/y/s/f;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->g()V

    throw p1
.end method
