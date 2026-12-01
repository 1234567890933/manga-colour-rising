.class public Lb/a0/y/q/e/h;
.super Lb/a0/y/q/e/c;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lb/a0/y/q/e/c<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb/a0/y/t/t/a;)V
    .locals 0

    invoke-static {p1, p2}, Lb/a0/y/q/f/g;->a(Landroid/content/Context;Lb/a0/y/t/t/a;)Lb/a0/y/q/f/g;

    move-result-object p1

    .line 1
    iget-object p1, p1, Lb/a0/y/q/f/g;->d:Lb/a0/y/q/f/f;

    .line 2
    invoke-direct {p0, p1}, Lb/a0/y/q/e/c;-><init>(Lb/a0/y/q/f/d;)V

    return-void
.end method


# virtual methods
.method public b(Lb/a0/y/s/p;)Z
    .locals 0

    iget-object p1, p1, Lb/a0/y/s/p;->j:Lb/a0/d;

    .line 1
    iget-boolean p1, p1, Lb/a0/d;->e:Z

    return p1
.end method

.method public c(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/lang/Boolean;

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method
