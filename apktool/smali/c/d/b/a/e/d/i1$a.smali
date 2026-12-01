.class public final Lc/d/b/a/e/d/i1$a;
.super Lc/d/b/a/e/d/u4$b;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/u4$b<",
        "Lc/d/b/a/e/d/i1;",
        "Lc/d/b/a/e/d/i1$a;",
        ">;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lc/d/b/a/e/d/i1;->J()Lc/d/b/a/e/d/i1;

    move-result-object v0

    invoke-direct {p0, v0}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/d/k1;)V
    .locals 0

    .line 1
    invoke-static {}, Lc/d/b/a/e/d/i1;->J()Lc/d/b/a/e/d/i1;

    move-result-object p1

    invoke-direct {p0, p1}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method


# virtual methods
.method public final k(J)Lc/d/b/a/e/d/i1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/i1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/i1;->t(Lc/d/b/a/e/d/i1;J)V

    return-object p0
.end method

.method public final l(Ljava/lang/String;)Lc/d/b/a/e/d/i1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/i1;

    invoke-static {v0, p1}, Lc/d/b/a/e/d/i1;->u(Lc/d/b/a/e/d/i1;Ljava/lang/String;)V

    return-object p0
.end method

.method public final m(J)Lc/d/b/a/e/d/i1$a;
    .locals 1

    iget-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/d/u4$b;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/d/u4$b;->d:Z

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/i1;

    invoke-static {v0, p1, p2}, Lc/d/b/a/e/d/i1;->y(Lc/d/b/a/e/d/i1;J)V

    return-object p0
.end method
