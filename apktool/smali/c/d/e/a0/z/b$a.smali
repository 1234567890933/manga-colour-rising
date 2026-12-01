.class public final Lc/d/e/a0/z/b$a;
.super Lc/d/e/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/e/a0/z/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/e/x<",
        "Ljava/util/Collection<",
        "TE;>;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/e/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/x<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final b:Lc/d/e/a0/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/a0/t<",
            "+",
            "Ljava/util/Collection<",
            "TE;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/e/i;Ljava/lang/reflect/Type;Lc/d/e/x;Lc/d/e/a0/t;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/i;",
            "Ljava/lang/reflect/Type;",
            "Lc/d/e/x<",
            "TE;>;",
            "Lc/d/e/a0/t<",
            "+",
            "Ljava/util/Collection<",
            "TE;>;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/e/x;-><init>()V

    new-instance v0, Lc/d/e/a0/z/n;

    invoke-direct {v0, p1, p3, p2}, Lc/d/e/a0/z/n;-><init>(Lc/d/e/i;Lc/d/e/x;Ljava/lang/reflect/Type;)V

    iput-object v0, p0, Lc/d/e/a0/z/b$a;->a:Lc/d/e/x;

    iput-object p4, p0, Lc/d/e/a0/z/b$a;->b:Lc/d/e/a0/t;

    return-void
.end method


# virtual methods
.method public a(Lc/d/e/c0/a;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lc/d/e/c0/a;->x()Lc/d/e/c0/b;

    move-result-object v0

    sget-object v1, Lc/d/e/c0/b;->j:Lc/d/e/c0/b;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Lc/d/e/c0/a;->t()V

    const/4 p1, 0x0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lc/d/e/a0/z/b$a;->b:Lc/d/e/a0/t;

    invoke-interface {v0}, Lc/d/e/a0/t;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-virtual {p1}, Lc/d/e/c0/a;->a()V

    :goto_0
    invoke-virtual {p1}, Lc/d/e/c0/a;->k()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/d/e/a0/z/b$a;->a:Lc/d/e/x;

    invoke-virtual {v1, p1}, Lc/d/e/x;->a(Lc/d/e/c0/a;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lc/d/e/c0/a;->g()V

    move-object p1, v0

    :goto_1
    return-object p1
.end method

.method public b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    .locals 2

    check-cast p2, Ljava/util/Collection;

    if-nez p2, :cond_0

    .line 1
    invoke-virtual {p1}, Lc/d/e/c0/c;->k()Lc/d/e/c0/c;

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Lc/d/e/c0/c;->c()Lc/d/e/c0/c;

    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lc/d/e/a0/z/b$a;->a:Lc/d/e/x;

    invoke-virtual {v1, p1, v0}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lc/d/e/c0/c;->g()Lc/d/e/c0/c;

    :goto_1
    return-void
.end method
