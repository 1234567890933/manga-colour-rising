.class public Lb/i/g/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lb/i/g/m;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(Lb/i/g/c;Lb/i/g/m;I)V
    .locals 0

    iput-object p2, p0, Lb/i/g/b;->b:Lb/i/g/m;

    iput p3, p0, Lb/i/g/b;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lb/i/g/b;->b:Lb/i/g/m;

    iget v1, p0, Lb/i/g/b;->c:I

    check-cast v0, Lb/i/d/d$a;

    .line 1
    iget-object v0, v0, Lb/i/d/d$a;->a:Lb/i/c/b/h$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lb/i/c/b/h$a;->d(I)V

    :cond_0
    return-void
.end method
