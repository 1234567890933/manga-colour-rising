.class public Lb/a0/y/q/f/c$a;
.super Landroid/content/BroadcastReceiver;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/a0/y/q/f/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/a0/y/q/f/c;


# direct methods
.method public constructor <init>(Lb/a0/y/q/f/c;)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/q/f/c$a;->a:Lb/a0/y/q/f/c;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    if-eqz p2, :cond_0

    iget-object v0, p0, Lb/a0/y/q/f/c$a;->a:Lb/a0/y/q/f/c;

    invoke-virtual {v0, p1, p2}, Lb/a0/y/q/f/c;->g(Landroid/content/Context;Landroid/content/Intent;)V

    :cond_0
    return-void
.end method
