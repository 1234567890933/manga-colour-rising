.class public final Lb/a0/d$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/a0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Lb/a0/n;

.field public b:Lb/a0/e;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lb/a0/n;->b:Lb/a0/n;

    iput-object v0, p0, Lb/a0/d$a;->a:Lb/a0/n;

    new-instance v0, Lb/a0/e;

    invoke-direct {v0}, Lb/a0/e;-><init>()V

    iput-object v0, p0, Lb/a0/d$a;->b:Lb/a0/e;

    return-void
.end method


# virtual methods
.method public a()Lb/a0/d;
    .locals 1

    new-instance v0, Lb/a0/d;

    invoke-direct {v0, p0}, Lb/a0/d;-><init>(Lb/a0/d$a;)V

    return-object v0
.end method
