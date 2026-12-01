.class public Lb/p/j;
.super Landroid/app/Service;
.source ""

# interfaces
.implements Lb/p/g;


# instance fields
.field public final b:Lb/p/q;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    new-instance v0, Lb/p/q;

    invoke-direct {v0, p0}, Lb/p/q;-><init>(Lb/p/g;)V

    iput-object v0, p0, Lb/p/j;->b:Lb/p/q;

    return-void
.end method


# virtual methods
.method public a()Lb/p/d;
    .locals 1

    iget-object v0, p0, Lb/p/j;->b:Lb/p/q;

    .line 1
    iget-object v0, v0, Lb/p/q;->a:Lb/p/h;

    return-object v0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    iget-object p1, p0, Lb/p/j;->b:Lb/p/q;

    .line 1
    sget-object v0, Lb/p/d$a;->ON_START:Lb/p/d$a;

    invoke-virtual {p1, v0}, Lb/p/q;->a(Lb/p/d$a;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public onCreate()V
    .locals 2

    iget-object v0, p0, Lb/p/j;->b:Lb/p/q;

    .line 1
    sget-object v1, Lb/p/d$a;->ON_CREATE:Lb/p/d$a;

    invoke-virtual {v0, v1}, Lb/p/q;->a(Lb/p/d$a;)V

    .line 2
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    return-void
.end method

.method public onDestroy()V
    .locals 2

    iget-object v0, p0, Lb/p/j;->b:Lb/p/q;

    .line 1
    sget-object v1, Lb/p/d$a;->ON_STOP:Lb/p/d$a;

    invoke-virtual {v0, v1}, Lb/p/q;->a(Lb/p/d$a;)V

    sget-object v1, Lb/p/d$a;->ON_DESTROY:Lb/p/d$a;

    invoke-virtual {v0, v1}, Lb/p/q;->a(Lb/p/d$a;)V

    .line 2
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void
.end method

.method public onStart(Landroid/content/Intent;I)V
    .locals 2

    iget-object v0, p0, Lb/p/j;->b:Lb/p/q;

    .line 1
    sget-object v1, Lb/p/d$a;->ON_START:Lb/p/d$a;

    invoke-virtual {v0, v1}, Lb/p/q;->a(Lb/p/d$a;)V

    .line 2
    invoke-super {p0, p1, p2}, Landroid/app/Service;->onStart(Landroid/content/Intent;I)V

    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, Landroid/app/Service;->onStartCommand(Landroid/content/Intent;II)I

    move-result p1

    return p1
.end method
