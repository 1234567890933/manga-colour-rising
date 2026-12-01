.class public final Lb/a0/y/s/u;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/s/t;


# instance fields
.field public final a:Lb/s/f;

.field public final b:Lb/s/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/s/b<",
            "Lb/a0/y/s/s;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb/s/f;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/s/u;->a:Lb/s/f;

    new-instance v0, Lb/a0/y/s/u$a;

    invoke-direct {v0, p0, p1}, Lb/a0/y/s/u$a;-><init>(Lb/a0/y/s/u;Lb/s/f;)V

    iput-object v0, p0, Lb/a0/y/s/u;->b:Lb/s/b;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lb/s/h;->d(Ljava/lang/String;I)Lb/s/h;

    move-result-object v0

    if-nez p1, :cond_0

    invoke-virtual {v0, v1}, Lb/s/h;->g(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1, p1}, Lb/s/h;->h(ILjava/lang/String;)V

    :goto_0
    iget-object p1, p0, Lb/a0/y/s/u;->a:Lb/s/f;

    invoke-virtual {p1}, Lb/s/f;->b()V

    iget-object p1, p0, Lb/a0/y/s/u;->a:Lb/s/f;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p1, v0, v2, v1}, Lb/s/l/b;->a(Lb/s/f;Lb/u/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    :goto_1
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lb/s/h;->i()V

    return-object v1

    :catchall_0
    move-exception v1

    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v0}, Lb/s/h;->i()V

    throw v1
.end method
