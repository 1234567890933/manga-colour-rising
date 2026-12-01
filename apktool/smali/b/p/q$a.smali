.class public Lb/p/q$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/p/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final b:Lb/p/h;

.field public final c:Lb/p/d$a;

.field public d:Z


# direct methods
.method public constructor <init>(Lb/p/h;Lb/p/d$a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/p/q$a;->d:Z

    iput-object p1, p0, Lb/p/q$a;->b:Lb/p/h;

    iput-object p2, p0, Lb/p/q$a;->c:Lb/p/d$a;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-boolean v0, p0, Lb/p/q$a;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/p/q$a;->b:Lb/p/h;

    iget-object v1, p0, Lb/p/q$a;->c:Lb/p/d$a;

    invoke-virtual {v0, v1}, Lb/p/h;->d(Lb/p/d$a;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/p/q$a;->d:Z

    :cond_0
    return-void
.end method
