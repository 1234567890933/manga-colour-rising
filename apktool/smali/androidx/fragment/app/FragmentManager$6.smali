.class public Landroidx/fragment/app/FragmentManager$6;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/p/e;


# virtual methods
.method public d(Lb/p/g;Lb/p/d$a;)V
    .locals 1

    sget-object p1, Lb/p/d$a;->ON_START:Lb/p/d$a;

    const/4 v0, 0x0

    if-eq p2, p1, :cond_1

    sget-object p1, Lb/p/d$a;->ON_DESTROY:Lb/p/d$a;

    if-eq p2, p1, :cond_0

    return-void

    :cond_0
    throw v0

    .line 1
    :cond_1
    throw v0
.end method
