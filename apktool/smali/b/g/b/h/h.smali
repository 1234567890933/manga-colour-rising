.class public Lb/g/b/h/h;
.super Lb/g/b/h/d;
.source ""

# interfaces
.implements Lb/g/b/h/g;


# instance fields
.field public l0:[Lb/g/b/h/d;

.field public m0:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lb/g/b/h/d;-><init>()V

    const/4 v0, 0x4

    new-array v0, v0, [Lb/g/b/h/d;

    iput-object v0, p0, Lb/g/b/h/h;->l0:[Lb/g/b/h/d;

    const/4 v0, 0x0

    iput v0, p0, Lb/g/b/h/h;->m0:I

    return-void
.end method


# virtual methods
.method public P(Ljava/util/ArrayList;ILb/g/b/h/l/n;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lb/g/b/h/l/n;",
            ">;I",
            "Lb/g/b/h/l/n;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget v2, p0, Lb/g/b/h/h;->m0:I

    if-ge v1, v2, :cond_0

    iget-object v2, p0, Lb/g/b/h/h;->l0:[Lb/g/b/h/d;

    aget-object v2, v2, v1

    invoke-virtual {p3, v2}, Lb/g/b/h/l/n;->a(Lb/g/b/h/d;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    :goto_1
    iget v1, p0, Lb/g/b/h/h;->m0:I

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Lb/g/b/h/h;->l0:[Lb/g/b/h/d;

    aget-object v1, v1, v0

    invoke-static {v1, p2, p1, p3}, Lb/e/a;->b(Lb/g/b/h/d;ILjava/util/ArrayList;Lb/g/b/h/l/n;)Lb/g/b/h/l/n;

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public a(Lb/g/b/h/e;)V
    .locals 0

    return-void
.end method
