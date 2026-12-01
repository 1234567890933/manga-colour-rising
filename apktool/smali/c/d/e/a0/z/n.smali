.class public final Lc/d/e/a0/z/n;
.super Lc/d/e/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/e/x<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/e/i;

.field public final b:Lc/d/e/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/e/x<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/reflect/Type;


# direct methods
.method public constructor <init>(Lc/d/e/i;Lc/d/e/x;Ljava/lang/reflect/Type;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/i;",
            "Lc/d/e/x<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/e/x;-><init>()V

    iput-object p1, p0, Lc/d/e/a0/z/n;->a:Lc/d/e/i;

    iput-object p2, p0, Lc/d/e/a0/z/n;->b:Lc/d/e/x;

    iput-object p3, p0, Lc/d/e/a0/z/n;->c:Ljava/lang/reflect/Type;

    return-void
.end method


# virtual methods
.method public a(Lc/d/e/c0/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/c0/a;",
            ")TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/e/a0/z/n;->b:Lc/d/e/x;

    invoke-virtual {v0, p1}, Lc/d/e/x;->a(Lc/d/e/c0/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public b(Lc/d/e/c0/c;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/e/c0/c;",
            "TT;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/e/a0/z/n;->b:Lc/d/e/x;

    iget-object v1, p0, Lc/d/e/a0/z/n;->c:Ljava/lang/reflect/Type;

    if-eqz p2, :cond_1

    .line 1
    const-class v2, Ljava/lang/Object;

    if-eq v1, v2, :cond_0

    instance-of v2, v1, Ljava/lang/reflect/TypeVariable;

    if-nez v2, :cond_0

    instance-of v2, v1, Ljava/lang/Class;

    if-eqz v2, :cond_1

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    .line 2
    :cond_1
    iget-object v2, p0, Lc/d/e/a0/z/n;->c:Ljava/lang/reflect/Type;

    if-eq v1, v2, :cond_3

    iget-object v0, p0, Lc/d/e/a0/z/n;->a:Lc/d/e/i;

    .line 3
    new-instance v2, Lc/d/e/b0/a;

    invoke-direct {v2, v1}, Lc/d/e/b0/a;-><init>(Ljava/lang/reflect/Type;)V

    .line 4
    invoke-virtual {v0, v2}, Lc/d/e/i;->c(Lc/d/e/b0/a;)Lc/d/e/x;

    move-result-object v0

    instance-of v1, v0, Lc/d/e/a0/z/j$a;

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    iget-object v1, p0, Lc/d/e/a0/z/n;->b:Lc/d/e/x;

    instance-of v2, v1, Lc/d/e/a0/z/j$a;

    if-nez v2, :cond_3

    move-object v0, v1

    :cond_3
    :goto_0
    invoke-virtual {v0, p1, p2}, Lc/d/e/x;->b(Lc/d/e/c0/c;Ljava/lang/Object;)V

    return-void
.end method
